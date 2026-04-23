import React, { useState, useEffect } from 'react';
import { useAuth } from '../context/AuthContext';
import { resourceAllocationService } from '../api/resourceAllocationService';
import SearchFilter from '../components/SearchFilter';
import ExportButton from '../components/ExportButton';
import {
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableHead,
  TableRow,
  Paper,
  Button,
  Typography,
  Dialog,
  DialogTitle,
  DialogContent,
  DialogActions,
  TextField,
  Box,
  Avatar,
  IconButton,
  Tooltip,
  Alert
} from '@mui/material';
import {
  Add as AddIcon,
  Delete as DeleteIcon,
  Assignment as AssignmentIcon,
  Person as PersonIcon,
  CalendarToday as CalendarIcon,
  Percent as PercentIcon
} from '@mui/icons-material';

const ResourceAllocations = () => {
  const { user } = useAuth();
  const isAdminOrManager = user?.role === 'ADMIN' || user?.role === 'MANAGER';
  const isDeveloper = user?.role === 'DEVELOPER';

  // Redirect if not ADMIN, MANAGER, or DEVELOPER
  if (!isAdminOrManager && !isDeveloper) {
    return (
      <Box sx={{ p: 3 }}>
        <Alert severity="error">
          Access denied. You don't have permission to view this page.
        </Alert>
      </Box>
    );
  }
  const [allocations, setAllocations] = useState([]);
  const [filteredAllocations, setFilteredAllocations] = useState([]);
  const [open, setOpen] = useState(false);
  const [searchTerm, setSearchTerm] = useState('');
  const [formData, setFormData] = useState({
    projectId: '',
    userId: '',
    allocationPercentage: '',
    startDate: '',
    endDate: ''
  });

  useEffect(() => {
    loadAllocations();
  }, []);

  useEffect(() => {
    filterAllocations();
  }, [allocations, searchTerm]);

  const loadAllocations = async () => {
    try {
      const data = await resourceAllocationService.getAllAllocations();
      setAllocations(data);
    } catch (error) {
      console.error('Error loading allocations:', error);
    }
  };

  const filterAllocations = () => {
    let filtered = allocations;

    if (searchTerm) {
      filtered = filtered.filter(allocation =>
        allocation.projectId?.toString().includes(searchTerm) ||
        allocation.userId?.toString().includes(searchTerm)
      );
    }

    setFilteredAllocations(filtered);
  };

  const handleOpen = () => setOpen(true);
  const handleClose = () => setOpen(false);

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await resourceAllocationService.createAllocation({
        ...formData,
        projectId: parseInt(formData.projectId),
        userId: parseInt(formData.userId),
        allocationPercentage: parseInt(formData.allocationPercentage)
      });
      handleClose();
      loadAllocations();
      setFormData({
        projectId: '',
        userId: '',
        allocationPercentage: '',
        startDate: '',
        endDate: ''
      });
    } catch (error) {
      console.error('Error creating allocation:', error);
    }
  };

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to delete this allocation?')) {
      try {
        await resourceAllocationService.deleteAllocation(id);
        loadAllocations();
      } catch (error) {
        console.error('Error deleting allocation:', error);
      }
    }
  };

  return (
    <Box>
      <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', mb: 4 }}>
        <Box>
          <Typography variant="h4" sx={{ fontWeight: 'bold' }}>
            Resource Allocation
          </Typography>
          <Typography variant="body2" color="text.secondary">
            Manage resource assignments across projects
          </Typography>
        </Box>
        <Button
          variant="contained"
          startIcon={<AddIcon />}
          onClick={handleOpen}
          disabled={!isAdminOrManager}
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
          Add Allocation
        </Button>
        <ExportButton data={filteredAllocations} filename="resource-allocations" title="Resource Allocation" />
      </Box>

      <SearchFilter
        searchValue={searchTerm}
        onSearchChange={setSearchTerm}
      />

      <TableContainer component={Paper} sx={{ borderRadius: 2, boxShadow: 3 }}>
        <Table>
          <TableHead sx={{ bgcolor: 'primary.main' }}>
            <TableRow>
              <TableCell sx={{ color: 'white', fontWeight: 'bold' }}>Project</TableCell>
              <TableCell sx={{ color: 'white', fontWeight: 'bold' }}>User</TableCell>
              <TableCell sx={{ color: 'white', fontWeight: 'bold' }}>Allocation</TableCell>
              <TableCell sx={{ color: 'white', fontWeight: 'bold' }}>Start Date</TableCell>
              <TableCell sx={{ color: 'white', fontWeight: 'bold' }}>End Date</TableCell>
              <TableCell sx={{ color: 'white', fontWeight: 'bold' }}>Actions</TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {filteredAllocations.map((allocation) => (
              <TableRow
                key={allocation.id}
                sx={{ '&:hover': { bgcolor: 'grey.50' } }}
              >
                <TableCell>
                  <Box sx={{ display: 'flex', alignItems: 'center', gap: 2 }}>
                    <Avatar sx={{ bgcolor: 'warning.main' }}>
                      <AssignmentIcon />
                    </Avatar>
                    <Typography variant="body2" sx={{ fontWeight: 500 }}>
                      {allocation.projectId}
                    </Typography>
                  </Box>
                </TableCell>
                <TableCell>
                  <Box sx={{ display: 'flex', alignItems: 'center', gap: 2 }}>
                    <Avatar sx={{ bgcolor: 'info.main' }}>
                      <PersonIcon />
                    </Avatar>
                    <Typography variant="body2" sx={{ fontWeight: 500 }}>
                      {allocation.userId}
                    </Typography>
                  </Box>
                </TableCell>
                <TableCell>
                  <Box sx={{ display: 'flex', alignItems: 'center', gap: 1 }}>
                    <PercentIcon fontSize="small" color="action" />
                    <Typography variant="body2" sx={{ fontWeight: 500 }}>
                      {allocation.allocationPercentage}%
                    </Typography>
                  </Box>
                </TableCell>
                <TableCell>
                  <Box sx={{ display: 'flex', alignItems: 'center', gap: 1 }}>
                    <CalendarIcon fontSize="small" color="action" />
                    <Typography variant="body2">{allocation.startDate}</Typography>
                  </Box>
                </TableCell>
                <TableCell>
                  <Box sx={{ display: 'flex', alignItems: 'center', gap: 1 }}>
                    <CalendarIcon fontSize="small" color="action" />
                    <Typography variant="body2">{allocation.endDate}</Typography>
                  </Box>
                </TableCell>
                <TableCell>
                  <Tooltip title="Delete Allocation">
                    <IconButton
                      color="error"
                      onClick={() => handleDelete(allocation.id)}
                      size="small"
                    >
                      <DeleteIcon />
                    </IconButton>
                  </Tooltip>
                </TableCell>
              </TableRow>
            ))}
          </TableBody>
        </Table>
      </TableContainer>

      <Dialog open={open} onClose={handleClose} maxWidth="sm" fullWidth>
        <DialogTitle sx={{ bgcolor: 'primary.main', color: 'white' }}>
          Add New Resource Allocation
        </DialogTitle>
        <DialogContent sx={{ pt: 3 }}>
          <TextField
            autoFocus
            fullWidth
            label="Project ID"
            name="projectId"
            value={formData.projectId}
            onChange={handleChange}
            margin="normal"
            required
            InputProps={{
              startAdornment: <AssignmentIcon sx={{ mr: 1, color: 'text.secondary' }} />
            }}
          />
          <TextField
            fullWidth
            label="User ID"
            name="userId"
            value={formData.userId}
            onChange={handleChange}
            margin="normal"
            required
            InputProps={{
              startAdornment: <PersonIcon sx={{ mr: 1, color: 'text.secondary' }} />
            }}
          />
          <TextField
            fullWidth
            label="Allocation Percentage"
            name="allocationPercentage"
            type="number"
            value={formData.allocationPercentage}
            onChange={handleChange}
            margin="normal"
            required
            InputProps={{
              startAdornment: <PercentIcon sx={{ mr: 1, color: 'text.secondary' }} />
            }}
          />
          <TextField
            fullWidth
            label="Start Date"
            name="startDate"
            type="date"
            value={formData.startDate}
            onChange={handleChange}
            margin="normal"
            required
            InputLabelProps={{ shrink: true }}
            InputProps={{
              startAdornment: <CalendarIcon sx={{ mr: 1, color: 'text.secondary' }} />
            }}
          />
          <TextField
            fullWidth
            label="End Date"
            name="endDate"
            type="date"
            value={formData.endDate}
            onChange={handleChange}
            margin="normal"
            required
            InputLabelProps={{ shrink: true }}
            InputProps={{
              startAdornment: <CalendarIcon sx={{ mr: 1, color: 'text.secondary' }} />
            }}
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
            Add Allocation
          </Button>
        </DialogActions>
      </Dialog>
    </Box>
  );
};

export default ResourceAllocations;
