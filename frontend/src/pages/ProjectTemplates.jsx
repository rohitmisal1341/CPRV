import React, { useState, useEffect } from 'react';
import { useAuth } from '../context/AuthContext';
import { projectTemplateService } from '../api/projectTemplateService';
import {
  Box,
  Paper,
  Typography,
  Button,
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableHead,
  TableRow,
  Dialog,
  DialogTitle,
  DialogContent,
  DialogActions,
  TextField,
  IconButton,
  Chip,
  Alert
} from '@mui/material';
import {
  Add as AddIcon,
  Delete as DeleteIcon,
  Edit as EditIcon,
  Description as DescriptionIcon
} from '@mui/icons-material';

const ProjectTemplates = () => {
  const { user } = useAuth();
  const [templates, setTemplates] = useState([]);
  const [open, setOpen] = useState(false);
  const [editMode, setEditMode] = useState(false);
  const [selectedTemplate, setSelectedTemplate] = useState(null);
  const [formData, setFormData] = useState({
    name: '',
    description: '',
    defaultStatus: 'ACTIVE',
    defaultDurationDays: '',
    defaultBudget: '',
    taskTemplates: ''
  });

  useEffect(() => {
    loadTemplates();
  }, []);

  const loadTemplates = async () => {
    const isAdminOrManager = user?.role === 'ADMIN' || user?.role === 'MANAGER';
    if (!isAdminOrManager) {
      return;
    }
    try {
      const data = await projectTemplateService.getAllTemplates();
      setTemplates(data);
    } catch (error) {
      console.error('Error loading templates:', error);
    }
  };

  const handleOpen = () => {
    setEditMode(false);
    setSelectedTemplate(null);
    setFormData({
      name: '',
      description: '',
      defaultStatus: 'ACTIVE',
      defaultDurationDays: '',
      defaultBudget: '',
      taskTemplates: ''
    });
    setOpen(true);
  };

  const handleEdit = (template) => {
    setEditMode(true);
    setSelectedTemplate(template);
    setFormData({
      name: template.name,
      description: template.description,
      defaultStatus: template.defaultStatus,
      defaultDurationDays: template.defaultDurationDays || '',
      defaultBudget: template.defaultBudget || '',
      taskTemplates: template.taskTemplates || ''
    });
    setOpen(true);
  };

  const handleClose = () => {
    setOpen(false);
    setFormData({
      name: '',
      description: '',
      defaultStatus: 'ACTIVE',
      defaultDurationDays: '',
      defaultBudget: '',
      taskTemplates: ''
    });
  };

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      if (editMode && selectedTemplate) {
        await projectTemplateService.updateTemplate(selectedTemplate.id, formData);
      } else {
        await projectTemplateService.createTemplate(formData);
      }
      handleClose();
      loadTemplates();
    } catch (error) {
      console.error('Error saving template:', error);
    }
  };

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to delete this template?')) {
      try {
        await projectTemplateService.deleteTemplate(id);
        loadTemplates();
      } catch (error) {
        console.error('Error deleting template:', error);
      }
    }
  };

  return (
    <Box>
      <Typography variant="h4" sx={{ fontWeight: 'bold', mb: 3 }}>
        Project Templates
      </Typography>

      {user?.role !== 'ADMIN' && user?.role !== 'MANAGER' && (
        <Alert severity="warning" sx={{ mb: 3 }}>
          Access denied. Project templates are only accessible to Admins and Managers.
        </Alert>
      )}

      <Box sx={{ mb: 3 }}>
        <Button
          variant="contained"
          startIcon={<AddIcon />}
          onClick={handleOpen}
          disabled={user?.role !== 'ADMIN' && user?.role !== 'MANAGER'}
          sx={{
            background: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
            minHeight: 48,
            py: 1.5,
            '&:hover': {
              background: 'linear-gradient(135deg, #5568d3 0%, #653a91 100%)',
              transform: 'translateY(-2px)',
              boxShadow: '0 8px 16px rgba(102, 126, 234, 0.3)',
            },
            '&:active': {
              transform: 'translateY(0)',
              boxShadow: '0 4px 8px rgba(102, 126, 234, 0.2)',
            },
            transition: 'all 0.2s ease'
          }}
        >
          Create Template
        </Button>
      </Box>

      <TableContainer component={Paper} sx={{ borderRadius: 2, boxShadow: 3 }}>
        <Table>
          <TableHead sx={{ bgcolor: 'primary.main' }}>
            <TableRow>
              <TableCell sx={{ color: 'white', fontWeight: 'bold' }}>Template Name</TableCell>
              <TableCell sx={{ color: 'white', fontWeight: 'bold' }}>Description</TableCell>
              <TableCell sx={{ color: 'white', fontWeight: 'bold' }}>Default Status</TableCell>
              <TableCell sx={{ color: 'white', fontWeight: 'bold' }}>Duration (Days)</TableCell>
              <TableCell sx={{ color: 'white', fontWeight: 'bold' }}>Default Budget</TableCell>
              <TableCell sx={{ color: 'white', fontWeight: 'bold' }}>Actions</TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {templates.length === 0 ? (
              <TableRow>
                <TableCell colSpan={6} sx={{ textAlign: 'center', py: 4 }}>
                  <Typography color="text.secondary">No templates found. Create your first template!</Typography>
                </TableCell>
              </TableRow>
            ) : (
              templates.map((template) => (
                <TableRow key={template.id} sx={{ '&:hover': { bgcolor: 'grey.50' } }}>
                  <TableCell>
                    <Box sx={{ display: 'flex', alignItems: 'center', gap: 1 }}>
                      <DescriptionIcon fontSize="small" color="primary" />
                      <Typography variant="body2" sx={{ fontWeight: 500 }}>
                        {template.name}
                      </Typography>
                    </Box>
                  </TableCell>
                  <TableCell>
                    <Typography variant="body2" sx={{ maxWidth: 200, overflow: 'hidden', textOverflow: 'ellipsis', whiteSpace: 'nowrap' }}>
                      {template.description}
                    </Typography>
                  </TableCell>
                  <TableCell>
                    <Chip label={template.defaultStatus} color="primary" size="small" />
                  </TableCell>
                  <TableCell>
                    <Typography variant="body2">{template.defaultDurationDays || '-'}</Typography>
                  </TableCell>
                  <TableCell>
                    <Typography variant="body2">
                      {template.defaultBudget ? `$${template.defaultBudget.toLocaleString()}` : '-'}
                    </Typography>
                  </TableCell>
                  <TableCell>
                    <Box sx={{ display: 'flex', gap: 1 }}>
                      <IconButton size="small" onClick={() => handleEdit(template)} color="primary">
                        <EditIcon fontSize="small" />
                      </IconButton>
                      <IconButton size="small" onClick={() => handleDelete(template.id)} color="error">
                        <DeleteIcon fontSize="small" />
                      </IconButton>
                    </Box>
                  </TableCell>
                </TableRow>
              ))
            )}
          </TableBody>
        </Table>
      </TableContainer>

      <Dialog open={open} onClose={handleClose} maxWidth="sm" fullWidth>
        <DialogTitle sx={{ bgcolor: 'primary.main', color: 'white' }}>
          {editMode ? 'Edit Template' : 'Create New Template'}
        </DialogTitle>
        <DialogContent sx={{ pt: 3 }}>
          <TextField
            autoFocus
            fullWidth
            label="Template Name"
            name="name"
            value={formData.name}
            onChange={handleChange}
            margin="normal"
            required
          />
          <TextField
            fullWidth
            label="Description"
            name="description"
            value={formData.description}
            onChange={handleChange}
            margin="normal"
            multiline
            rows={3}
          />
          <TextField
            fullWidth
            label="Default Status"
            name="defaultStatus"
            select
            value={formData.defaultStatus}
            onChange={handleChange}
            margin="normal"
          >
            <option value="ACTIVE">Active</option>
            <option value="PENDING">Pending</option>
            <option value="ON_HOLD">On Hold</option>
          </TextField>
          <TextField
            fullWidth
            label="Default Duration (Days)"
            name="defaultDurationDays"
            type="number"
            value={formData.defaultDurationDays}
            onChange={handleChange}
            margin="normal"
          />
          <TextField
            fullWidth
            label="Default Budget"
            name="defaultBudget"
            type="number"
            value={formData.defaultBudget}
            onChange={handleChange}
            margin="normal"
          />
          <TextField
            fullWidth
            label="Task Templates (JSON)"
            name="taskTemplates"
            value={formData.taskTemplates}
            onChange={handleChange}
            margin="normal"
            multiline
            rows={3}
            helperText="JSON array of task templates"
          />
        </DialogContent>
        <DialogActions sx={{ p: 3 }}>
          <Button onClick={handleClose}>Cancel</Button>
          <Button
            variant="contained"
            onClick={handleSubmit}
            sx={{
              background: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
              '&:hover': {
                background: 'linear-gradient(135deg, #5568d3 0%, #653a91 100%)',
              }
            }}
          >
            {editMode ? 'Update' : 'Create'}
          </Button>
        </DialogActions>
      </Dialog>
    </Box>
  );
};

export default ProjectTemplates;
