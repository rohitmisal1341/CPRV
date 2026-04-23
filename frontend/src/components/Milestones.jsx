import React, { useState, useEffect } from 'react';
import { milestoneService } from '../api/milestoneService';
import {
  Box,
  Typography,
  TextField,
  Button,
  List,
  ListItem,
  ListItemText,
  Paper,
  Dialog,
  DialogTitle,
  DialogContent,
  DialogActions,
  MenuItem,
  Chip,
  IconButton
} from '@mui/material';
import {
  Flag as FlagIcon,
  Add as AddIcon,
  Delete as DeleteIcon,
  CheckCircle as CheckCircleIcon,
  RadioButtonUnchecked as RadioButtonUncheckedIcon
} from '@mui/icons-material';

const Milestones = ({ projectId }) => {
  const [milestones, setMilestones] = useState([]);
  const [open, setOpen] = useState(false);
  const [formData, setFormData] = useState({
    name: '',
    description: '',
    status: 'PENDING',
    dueDate: ''
  });

  useEffect(() => {
    if (projectId) {
      loadMilestones();
    }
  }, [projectId]);

  const loadMilestones = async () => {
    try {
      const data = await milestoneService.getMilestonesByProject(projectId);
      setMilestones(data);
    } catch (error) {
      console.error('Error loading milestones:', error);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await milestoneService.createMilestone({
        ...formData,
        projectId: projectId
      });
      setOpen(false);
      setFormData({ name: '', description: '', status: 'PENDING', dueDate: '' });
      loadMilestones();
    } catch (error) {
      console.error('Error creating milestone:', error);
    }
  };

  const handleStatusUpdate = async (milestoneId, currentStatus) => {
    const newStatus = currentStatus === 'COMPLETED' ? 'PENDING' : 'COMPLETED';
    try {
      await milestoneService.updateMilestoneStatus(milestoneId, newStatus);
      loadMilestones();
    } catch (error) {
      console.error('Error updating milestone status:', error);
    }
  };

  const handleDelete = async (milestoneId) => {
    try {
      await milestoneService.deleteMilestone(milestoneId);
      loadMilestones();
    } catch (error) {
      console.error('Error deleting milestone:', error);
    }
  };

  const getStatusColor = (status) => {
    switch (status) {
      case 'COMPLETED': return 'success';
      case 'IN_PROGRESS': return 'info';
      case 'PENDING': return 'warning';
      case 'OVERDUE': return 'error';
      default: return 'default';
    }
  };

  return (
    <Paper sx={{ p: 3, mt: 3 }}>
      <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', mb: 3 }}>
        <Typography variant="h6" component="div" sx={{ fontWeight: 'bold', display: 'flex', alignItems: 'center', gap: 1 }}>
          <FlagIcon />
          Milestones ({milestones.length})
        </Typography>
        <Button
          variant="contained"
          startIcon={<AddIcon />}
          onClick={() => setOpen(true)}
          size="small"
          sx={{
            background: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
            '&:hover': {
              background: 'linear-gradient(135deg, #5568d3 0%, #653a91 100%)',
            }
          }}
        >
          Add Milestone
        </Button>
      </Box>

      <List>
        {milestones.length === 0 ? (
          <ListItem>
            <ListItemText primary="No milestones yet. Add your first milestone!" sx={{ color: 'text.secondary', textAlign: 'center' }} />
          </ListItem>
        ) : (
          milestones.map((milestone) => (
            <ListItem
              key={milestone.id}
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
                    onClick={() => handleStatusUpdate(milestone.id, milestone.status)}
                    size="small"
                    color={milestone.status === 'COMPLETED' ? 'success' : 'default'}
                  >
                    {milestone.status === 'COMPLETED' ? <CheckCircleIcon /> : <RadioButtonUncheckedIcon />}
                  </IconButton>
                  <IconButton
                    edge="end"
                    onClick={() => handleDelete(milestone.id)}
                    size="small"
                    color="error"
                  >
                    <DeleteIcon />
                  </IconButton>
                </>
              }
            >
              <ListItemText
                primary={
                  <Box sx={{ display: 'flex', alignItems: 'center', gap: 1 }}>
                    <Typography variant="body2" sx={{ fontWeight: 500 }}>
                      {milestone.name}
                    </Typography>
                    <Chip
                      label={milestone.status}
                      color={getStatusColor(milestone.status)}
                      size="small"
                    />
                  </Box>
                }
                secondary={
                  <Box>
                    {milestone.description && (
                      <Typography variant="caption" display="block">
                        {milestone.description}
                      </Typography>
                    )}
                    {milestone.dueDate && (
                      <Typography variant="caption" color="text.secondary">
                        Due: {new Date(milestone.dueDate).toLocaleDateString()}
                      </Typography>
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
          Add Milestone
        </DialogTitle>
        <DialogContent sx={{ pt: 3 }}>
          <TextField
            fullWidth
            label="Milestone Name"
            value={formData.name}
            onChange={(e) => setFormData({ ...formData, name: e.target.value })}
            margin="normal"
            required
          />
          <TextField
            fullWidth
            label="Description"
            value={formData.description}
            onChange={(e) => setFormData({ ...formData, description: e.target.value })}
            margin="normal"
            multiline
            rows={2}
          />
          <TextField
            fullWidth
            label="Status"
            select
            value={formData.status}
            onChange={(e) => setFormData({ ...formData, status: e.target.value })}
            margin="normal"
          >
            <MenuItem value="PENDING">Pending</MenuItem>
            <MenuItem value="IN_PROGRESS">In Progress</MenuItem>
            <MenuItem value="COMPLETED">Completed</MenuItem>
          </TextField>
          <TextField
            fullWidth
            label="Due Date"
            type="date"
            value={formData.dueDate}
            onChange={(e) => setFormData({ ...formData, dueDate: e.target.value })}
            margin="normal"
            InputLabelProps={{ shrink: true }}
          />
        </DialogContent>
        <DialogActions sx={{ p: 3 }}>
          <Button onClick={() => setOpen(false)}>Cancel</Button>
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
            Add Milestone
          </Button>
        </DialogActions>
      </Dialog>
    </Paper>
  );
};

export default Milestones;
