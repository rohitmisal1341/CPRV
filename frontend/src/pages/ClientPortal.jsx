import React, { useState, useEffect } from 'react';
import { useAuth } from '../context/AuthContext';
import { projectService } from '../api/projectService';
import { taskService } from '../api/taskService';
import {
  Box,
  Paper,
  Typography,
  Grid,
  Card,
  CardContent,
  Chip,
  LinearProgress,
  List,
  ListItem,
  ListItemText,
  ListItemIcon
} from '@mui/material';
import {
  Assignment as AssignmentIcon,
  Schedule as ScheduleIcon,
  CheckCircle as CheckCircleIcon,
  AccessTime as AccessTimeIcon
} from '@mui/icons-material';

const ClientPortal = () => {
  const { user } = useAuth();
  const [projects, setProjects] = useState([]);
  const [tasks, setTasks] = useState([]);

  useEffect(() => {
    loadClientData();
  }, [user]);

  const loadClientData = async () => {
    try {
      const projectsData = await projectService.getAllProjects();
      const clientProjects = projectsData.filter(p => p.clientId === user?.id);
      setProjects(clientProjects);

      const tasksData = await taskService.getAllTasks();
      const clientTasks = tasksData.filter(t => t.assignedTo === user?.id);
      setTasks(clientTasks);
    } catch (error) {
      console.error('Error loading client data:', error);
    }
  };

  const getProjectProgress = (projectId) => {
    const projectTasks = tasks.filter(t => t.projectId === projectId);
    if (projectTasks.length === 0) return 0;
    const completedTasks = projectTasks.filter(t => t.status === 'COMPLETED').length;
    return Math.round((completedTasks / projectTasks.length) * 100);
  };

  const getProjectStatusColor = (status) => {
    switch (status) {
      case 'ACTIVE': return 'success';
      case 'COMPLETED': return 'default';
      case 'ON_HOLD': return 'warning';
      case 'CANCELLED': return 'error';
      default: return 'default';
    }
  };

  return (
    <Box>
      <Typography variant="h4" sx={{ fontWeight: 'bold', mb: 3 }}>
        Client Portal
      </Typography>

      <Grid container spacing={3}>
        <Grid item xs={12} md={4}>
          <Card sx={{ bgcolor: 'primary.main', color: 'white' }}>
            <CardContent>
              <Typography variant="h6" sx={{ fontWeight: 'bold' }}>
                My Projects
              </Typography>
              <Typography variant="h3" sx={{ fontWeight: 'bold', mt: 2 }}>
                {projects.length}
              </Typography>
            </CardContent>
          </Card>
        </Grid>

        <Grid item xs={12} md={4}>
          <Card sx={{ bgcolor: 'success.main', color: 'white' }}>
            <CardContent>
              <Typography variant="h6" sx={{ fontWeight: 'bold' }}>
                Active Tasks
              </Typography>
              <Typography variant="h3" sx={{ fontWeight: 'bold', mt: 2 }}>
                {tasks.filter(t => t.status !== 'COMPLETED').length}
              </Typography>
            </CardContent>
          </Card>
        </Grid>

        <Grid item xs={12} md={4}>
          <Card sx={{ bgcolor: 'warning.main', color: 'white' }}>
            <CardContent>
              <Typography variant="h6" sx={{ fontWeight: 'bold' }}>
                Completed Tasks
              </Typography>
              <Typography variant="h3" sx={{ fontWeight: 'bold', mt: 2 }}>
                {tasks.filter(t => t.status === 'COMPLETED').length}
              </Typography>
            </CardContent>
          </Card>
        </Grid>
      </Grid>

      <Typography variant="h5" sx={{ fontWeight: 'bold', mt: 4, mb: 2 }}>
        My Projects
      </Typography>

      <Grid container spacing={3}>
        {projects.length === 0 ? (
          <Grid item xs={12}>
            <Paper sx={{ p: 3, textAlign: 'center' }}>
              <Typography color="text.secondary">No projects assigned to you yet.</Typography>
            </Paper>
          </Grid>
        ) : (
          projects.map((project) => (
            <Grid item xs={12} md={6} key={project.id}>
              <Card sx={{ height: '100%' }}>
                <CardContent>
                  <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', mb: 2 }}>
                    <Typography variant="h6" sx={{ fontWeight: 'bold' }}>
                      {project.name}
                    </Typography>
                    <Chip label={project.status} color={getProjectStatusColor(project.status)} size="small" />
                  </Box>
                  
                  <Typography variant="body2" color="text.secondary" sx={{ mb: 2 }}>
                    {project.description}
                  </Typography>

                  <Box sx={{ mb: 2 }}>
                    <Box sx={{ display: 'flex', justifyContent: 'space-between', mb: 1 }}>
                      <Typography variant="caption">Progress</Typography>
                      <Typography variant="caption">{getProjectProgress(project.id)}%</Typography>
                    </Box>
                    <LinearProgress
                      variant="determinate"
                      value={getProjectProgress(project.id)}
                      sx={{ height: 8, borderRadius: 4 }}
                    />
                  </Box>

                  <Typography variant="caption" color="text.secondary">
                    Budget: ${project.budget?.toLocaleString()}
                  </Typography>
                </CardContent>
              </Card>
            </Grid>
          ))
        )}
      </Grid>

      <Typography variant="h5" sx={{ fontWeight: 'bold', mt: 4, mb: 2 }}>
        My Tasks
      </Typography>

      <Paper>
        <List>
          {tasks.length === 0 ? (
            <ListItem>
              <ListItemText primary="No tasks assigned to you yet." sx={{ textAlign: 'center' }} />
            </ListItem>
          ) : (
            tasks.map((task) => (
              <ListItem key={task.id} divider>
                <ListItemIcon>
                  {task.status === 'COMPLETED' ? (
                    <CheckCircleIcon color="success" />
                  ) : (
                    <AccessTimeIcon color="primary" />
                  )}
                </ListItemIcon>
                <ListItemText
                  primary={task.title}
                  secondary={
                    <Box sx={{ mt: 0.5 }}>
                      <Typography variant="caption" component="div" display="block">
                        Project: {task.projectId}
                      </Typography>
                      <Chip label={task.status} size="small" sx={{ mt: 0.5 }} />
                      <Chip label={task.priority} color={task.priority === 'HIGH' ? 'error' : 'default'} size="small" sx={{ mt: 0.5, ml: 0.5 }} />
                    </Box>
                  }
                />
              </ListItem>
            ))
          )}
        </List>
      </Paper>
    </Box>
  );
};

export default ClientPortal;
