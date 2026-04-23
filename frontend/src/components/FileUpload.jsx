import React, { useState, useEffect } from 'react';
import { fileService } from '../api/fileService';
import {
  Box,
  Typography,
  Button,
  List,
  ListItem,
  ListItemText,
  ListItemSecondaryAction,
  IconButton,
  Paper,
  Dialog,
  DialogTitle,
  DialogContent,
  DialogActions,
  TextField,
  Chip
} from '@mui/material';
import {
  CloudUpload as CloudUploadIcon,
  Download as DownloadIcon,
  Delete as DeleteIcon,
  Description as DescriptionIcon,
  AttachFile as AttachFileIcon
} from '@mui/icons-material';

const FileUpload = ({ projectId }) => {
  const [files, setFiles] = useState([]);
  const [open, setOpen] = useState(false);
  const [selectedFile, setSelectedFile] = useState(null);
  const [description, setDescription] = useState('');
  const [uploading, setUploading] = useState(false);

  useEffect(() => {
    loadFiles();
  }, [projectId]);

  const loadFiles = async () => {
    try {
      const data = await fileService.getFilesByProject(projectId);
      setFiles(data);
    } catch (error) {
      console.error('Error loading files:', error);
    }
  };

  const handleFileSelect = (e) => {
    setSelectedFile(e.target.files[0]);
  };

  const handleUpload = async () => {
    if (!selectedFile) return;

    setUploading(true);
    try {
      await fileService.uploadFile(selectedFile, projectId, description);
      setOpen(false);
      setSelectedFile(null);
      setDescription('');
      loadFiles();
    } catch (error) {
      console.error('Error uploading file:', error);
    } finally {
      setUploading(false);
    }
  };

  const handleDownload = (fileId, fileName) => {
    fileService.downloadFile(fileId, fileName);
  };

  const handleDelete = async (fileId) => {
    try {
      await fileService.deleteFile(fileId);
      loadFiles();
    } catch (error) {
      console.error('Error deleting file:', error);
    }
  };

  const formatFileSize = (bytes) => {
    if (bytes === 0) return '0 Bytes';
    const k = 1024;
    const sizes = ['Bytes', 'KB', 'MB', 'GB'];
    const i = Math.floor(Math.log(bytes) / Math.log(k));
    return Math.round(bytes / Math.pow(k, i) * 100) / 100 + ' ' + sizes[i];
  };

  return (
    <Paper sx={{ p: 3, mt: 3 }}>
      <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', mb: 2 }}>
        <Typography variant="h6" component="div" sx={{ fontWeight: 'bold', display: 'flex', alignItems: 'center', gap: 1 }}>
          <AttachFileIcon />
          Project Files ({files.length})
        </Typography>
        <Button
          variant="contained"
          startIcon={<CloudUploadIcon />}
          onClick={() => setOpen(true)}
          sx={{
            background: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
            '&:hover': {
              background: 'linear-gradient(135deg, #5568d3 0%, #653a91 100%)',
            }
          }}
        >
          Upload File
        </Button>
      </Box>

      <List>
        {files.length === 0 ? (
          <ListItem>
            <ListItemText 
              primary="No files uploaded yet" 
              sx={{ color: 'text.secondary', textAlign: 'center' }} 
            />
          </ListItem>
        ) : (
          files.map((file) => (
            <ListItem
              key={file.id}
              sx={{
                bgcolor: 'grey.50',
                borderRadius: 2,
                mb: 1,
                px: 2
              }}
              secondaryAction={
                <>
                  <IconButton
                    edge="end"
                    onClick={() => handleDownload(file.id, file.fileName)}
                    sx={{ mr: 1 }}
                    color="primary"
                  >
                    <DownloadIcon />
                  </IconButton>
                  <IconButton
                    edge="end"
                    onClick={() => handleDelete(file.id)}
                    color="error"
                  >
                    <DeleteIcon />
                  </IconButton>
                </>
              }
            >
              <DescriptionIcon sx={{ mr: 2, color: 'primary.main' }} />
              <ListItemText
                primary={file.fileName}
                secondary={
                  <Box sx={{ display: 'flex', alignItems: 'center', gap: 1, mt: 0.5 }}>
                    <Typography variant="caption">
                      {formatFileSize(file.fileSize)}
                    </Typography>
                    {file.description && (
                      <>
                        <Typography variant="caption">•</Typography>
                        <Typography variant="caption">{file.description}</Typography>
                      </>
                    )}
                  </Box>
                }
                primaryTypographyProps={{ sx: { fontWeight: 500 } }}
              />
            </ListItem>
          ))
        )}
      </List>

      <Dialog open={open} onClose={() => setOpen(false)} maxWidth="sm" fullWidth>
        <DialogTitle sx={{ bgcolor: 'primary.main', color: 'white' }}>
          Upload File
        </DialogTitle>
        <DialogContent sx={{ pt: 3 }}>
          <input
            type="file"
            onChange={handleFileSelect}
            style={{ display: 'none' }}
            id="file-upload-input"
          />
          <label htmlFor="file-upload-input">
            <Button
              variant="outlined"
              component="span"
              fullWidth
              sx={{ mb: 2 }}
            >
              {selectedFile ? selectedFile.name : 'Select File'}
            </Button>
          </label>
          <TextField
            fullWidth
            label="Description (optional)"
            value={description}
            onChange={(e) => setDescription(e.target.value)}
            margin="normal"
            multiline
            rows={2}
          />
        </DialogContent>
        <DialogActions sx={{ p: 3 }}>
          <Button onClick={() => setOpen(false)}>Cancel</Button>
          <Button
            variant="contained"
            onClick={handleUpload}
            disabled={!selectedFile || uploading}
            sx={{
              background: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
              '&:hover': {
                background: 'linear-gradient(135deg, #5568d3 0%, #653a91 100%)',
              }
            }}
          >
            {uploading ? 'Uploading...' : 'Upload'}
          </Button>
        </DialogActions>
      </Dialog>
    </Paper>
  );
};

export default FileUpload;
