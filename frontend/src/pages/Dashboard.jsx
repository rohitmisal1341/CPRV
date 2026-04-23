import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { userService } from '../api/userService';
import { clientService } from '../api/clientService';
import { projectService } from '../api/projectService';
import { taskService } from '../api/taskService';
import {
  Grid,
  Paper,
  Typography,
  Box,
  Card,
  CardContent,
  Avatar,
  Chip,
  CircularProgress,
  Alert
} from '@mui/material';
import {
  People as PeopleIcon,
  Business as BusinessIcon,
  Assignment as AssignmentIcon,
  Schedule as ScheduleIcon,
  TrendingUp as TrendingUpIcon,
  AccountCircle as AccountCircleIcon
} from '@mui/icons-material';
import {
  PieChart,
  Pie,
  Cell,
  BarChart,
  Bar,
  XAxis,
  YAxis,
  CartesianGrid,
  Tooltip as RechartsTooltip,
  Legend,
  ResponsiveContainer
} from 'recharts';

const StatCard = ({ title, value, icon, color, onClick, loading }) => (
  <Card
    sx={{
      height: '100%',
      cursor: onClick ? 'pointer' : 'default',
      transition: 'all 0.3s cubic-bezier(0.4, 0, 0.2, 1)',
      background: 'linear-gradient(135deg, rgba(255, 255, 255, 0.05) 0%, rgba(255, 255, 255, 0.02) 100%)',
      border: '1px solid rgba(255, 255, 255, 0.1)',
      backdropFilter: 'blur(10px)',
      '&:hover': onClick ? {
        transform: 'translateY(-8px) scale(1.02)',
        boxShadow: '0 20px 40px rgba(0, 0, 0, 0.3)',
        borderColor: color
      } : {},
      '&:active': onClick ? {
        transform: 'translateY(-4px) scale(0.98)',
        boxShadow: '0 10px 20px rgba(0, 0, 0, 0.2)',
      } : {}
    }}
    onClick={onClick}
    role={onClick ? 'button' : undefined}
    tabIndex={onClick ? 0 : undefined}
    onKeyPress={(e) => {
      if (onClick && (e.key === 'Enter' || e.key === ' ')) {
        onClick();
      }
    }}
  >
    <CardContent sx={{ p: 3 }}>
      <Box sx={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between', mb: 3 }}>
        <Avatar 
          sx={{ 
            bgcolor: `linear-gradient(135deg, ${color} 0%, ${color}dd 100%)`,
            width: 64, 
            height: 64,
            boxShadow: `0 8px 24px ${color}40`
          }}
        >
          {loading ? <CircularProgress size={28} color="inherit" /> : icon}
        </Avatar>
        <Chip 
          label="+12%" 
          size="small" 
          sx={{ 
            fontWeight: 600,
            bgcolor: 'rgba(34, 197, 94, 0.1)',
            color: '#22c55e',
            border: '1px solid rgba(34, 197, 94, 0.2)'
          }} 
        />
      </Box>
      <Typography variant="h3" component="div" sx={{ fontWeight: 700, mb: 1, fontSize: '2rem', color: 'white' }}>
        {loading ? '...' : value}
      </Typography>
      <Typography variant="body2" sx={{ color: 'rgba(255, 255, 255, 0.6)', fontWeight: 500 }}>
        {title}
      </Typography>
    </CardContent>
  </Card>
);

const Dashboard = () => {
  const { user } = useAuth();
  const navigate = useNavigate();
  const [stats, setStats] = useState({
    users: 0,
    clients: 0,
    projects: 0,
    tasks: 0
  });
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [projects, setProjects] = useState([]);
  const [tasks, setTasks] = useState([]);

  const COLORS = ['#1976d2', '#2e7d32', '#ed6c02', '#9c27b0', '#d32f2f'];

  useEffect(() => {
    fetchDashboardData();
  }, []);

  const fetchDashboardData = async () => {
    setLoading(true);
    setError(null);
    try {
      const isAdminOrManager = user?.role === 'ADMIN' || user?.role === 'MANAGER';
      
      let usersData = [];
      let clientsData = [];
      let projectsData = [];
      let tasksData = [];

      if (isAdminOrManager) {
        [usersData, clientsData, projectsData, tasksData] = await Promise.all([
          userService.getAllUsers().catch(() => []),
          clientService.getAllClients().catch(() => []),
          projectService.getAllProjects().catch(() => []),
          taskService.getAllTasks().catch(() => [])
        ]);
      } else {
        // For DEVELOPERs and CLIENTs, fetch only their relevant data
        [projectsData, tasksData] = await Promise.all([
          projectService.getAllProjects().catch(() => []),
          taskService.getAllTasks().catch(() => [])
        ]);
      }

      setStats({
        users: isAdminOrManager ? usersData.length : 0,
        clients: isAdminOrManager ? clientsData.length : 0,
        projects: projectsData.length,
        tasks: tasksData.length
      });
      setProjects(projectsData);
      setTasks(tasksData);
    } catch (err) {
      setError('Failed to load dashboard data');
      console.error('Error fetching dashboard data:', err);
    } finally {
      setLoading(false);
    }
  };

  const projectStatusData = [
    { name: 'Active', value: projects.filter(p => p.status === 'ACTIVE').length },
    { name: 'Completed', value: projects.filter(p => p.status === 'COMPLETED').length },
    { name: 'On Hold', value: projects.filter(p => p.status === 'ON_HOLD').length },
    { name: 'Cancelled', value: projects.filter(p => p.status === 'CANCELLED').length }
  ].filter(item => item.value > 0);

  const taskPriorityData = [
    { name: 'High', value: tasks.filter(t => t.priority === 'HIGH').length },
    { name: 'Medium', value: tasks.filter(t => t.priority === 'MEDIUM').length },
    { name: 'Low', value: tasks.filter(t => t.priority === 'LOW').length }
  ];

  if (loading) {
    return (
      <Box sx={{ display: 'flex', justifyContent: 'center', alignItems: 'center', minHeight: '50vh' }}>
        <CircularProgress />
      </Box>
    );
  }

  return (
    <Box>
      <Box sx={{ mb: 5 }}>
        <Typography variant="h3" component="h1" sx={{ fontWeight: 700, mb: 1.5, color: 'white', fontSize: '2.25rem' }}>
          Welcome back, {user?.name}!
        </Typography>
        <Typography variant="body1" sx={{ color: 'rgba(255, 255, 255, 0.6)', fontSize: '1.1rem' }}>
          Here's what's happening with your projects today.
        </Typography>
      </Box>

      {error && (
        <Alert severity="error" sx={{ mb: 3, bgcolor: 'rgba(239, 68, 68, 0.1)', color: '#ef4444', border: '1px solid rgba(239, 68, 68, 0.2)' }}>
          {error}
        </Alert>
      )}

      <Grid container spacing={3} sx={{ mb: 4 }}>
        <Grid item xs={12} sm={6} md={3}>
          <StatCard
            title="Total Users"
            value={stats.users}
            icon={<PeopleIcon />}
            color="#1976d2"
            onClick={() => navigate('/users')}
            loading={loading}
          />
        </Grid>
        <Grid item xs={12} sm={6} md={3}>
          <StatCard
            title="Active Clients"
            value={stats.clients}
            icon={<BusinessIcon />}
            color="#2e7d32"
            onClick={() => navigate('/clients')}
            loading={loading}
          />
        </Grid>
        <Grid item xs={12} sm={6} md={3}>
          <StatCard
            title="Projects"
            value={stats.projects}
            icon={<AssignmentIcon />}
            color="#ed6c02"
            onClick={() => navigate('/projects')}
            loading={loading}
          />
        </Grid>
        <Grid item xs={12} sm={6} md={3}>
          <StatCard
            title="Tasks"
            value={stats.tasks}
            icon={<ScheduleIcon />}
            color="#9c27b0"
            onClick={() => navigate('/tasks')}
            loading={loading}
          />
        </Grid>
      </Grid>

      <Grid container spacing={4} sx={{ mb: 5 }}>
        <Grid item xs={12} md={6}>
          <Paper sx={{ p: 4, height: '100%', background: 'rgba(255, 255, 255, 0.02)', border: '1px solid rgba(255, 255, 255, 0.1)', backdropFilter: 'blur(10px)' }}>
            <Typography variant="h6" sx={{ fontWeight: 700, mb: 3, color: 'white', fontSize: '1.25rem' }}>
              Project Status Distribution
            </Typography>
            {projectStatusData.length > 0 ? (
              <ResponsiveContainer width="100%" height={300}>
                <PieChart>
                  <Pie
                    data={projectStatusData}
                    cx="50%"
                    cy="50%"
                    labelLine={false}
                    label={({ name, percent }) => `${name} ${(percent * 100).toFixed(0)}%`}
                    outerRadius={90}
                    fill="#8884d8"
                    dataKey="value"
                  >
                    {projectStatusData.map((entry, index) => (
                      <Cell key={`cell-${index}`} fill={COLORS[index % COLORS.length]} />
                    ))}
                  </Pie>
                  <RechartsTooltip />
                  <Legend />
                </PieChart>
              </ResponsiveContainer>
            ) : (
              <Box sx={{ textAlign: 'center', py: 8, color: 'rgba(255, 255, 255, 0.5)' }}>
                No project data available
              </Box>
            )}
          </Paper>
        </Grid>
        <Grid item xs={12} md={6}>
          <Paper sx={{ p: 4, height: '100%', background: 'rgba(255, 255, 255, 0.02)', border: '1px solid rgba(255, 255, 255, 0.1)', backdropFilter: 'blur(10px)' }}>
            <Typography variant="h6" sx={{ fontWeight: 700, mb: 3, color: 'white', fontSize: '1.25rem' }}>
              Task Priority Distribution
            </Typography>
            {taskPriorityData.some(d => d.value > 0) ? (
              <ResponsiveContainer width="100%" height={300}>
                <BarChart data={taskPriorityData}>
                  <CartesianGrid strokeDasharray="3 3" stroke="rgba(255, 255, 255, 0.1)" />
                  <XAxis dataKey="name" stroke="rgba(255, 255, 255, 0.5)" />
                  <YAxis stroke="rgba(255, 255, 255, 0.5)" />
                  <RechartsTooltip />
                  <Legend />
                  <Bar dataKey="value" fill="#667eea" radius={[4, 4, 0, 0]} />
                </BarChart>
              </ResponsiveContainer>
            ) : (
              <Box sx={{ textAlign: 'center', py: 8, color: 'rgba(255, 255, 255, 0.5)' }}>
                No task data available
              </Box>
            )}
          </Paper>
        </Grid>
      </Grid>

      <Grid container spacing={4}>
        <Grid item xs={12} md={8}>
          <Paper sx={{ p: 4, height: '100%', background: 'rgba(255, 255, 255, 0.02)', border: '1px solid rgba(255, 255, 255, 0.1)', backdropFilter: 'blur(10px)' }}>
            <Box sx={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between', mb: 4 }}>
              <Typography variant="h6" sx={{ fontWeight: 700, color: 'white', fontSize: '1.25rem' }}>
                Recent Activity
              </Typography>
              <TrendingUpIcon sx={{ color: '#667eea' }} />
            </Box>
            <Box sx={{ display: 'flex', flexDirection: 'column', gap: 2 }}>
              {stats.projects === 0 && stats.clients === 0 && stats.tasks === 0 ? (
                <Box sx={{ textAlign: 'center', py: 4 }}>
                  <Typography variant="body2" color="text.secondary">
                    No activity yet. Start by creating users, clients, projects, or tasks.
                  </Typography>
                </Box>
              ) : (
                <>
                  <Box
                    sx={{
                      display: 'flex',
                      alignItems: 'center',
                      p: 3,
                      bgcolor: 'rgba(102, 126, 234, 0.1)',
                      borderRadius: 2,
                      border: '1px solid rgba(102, 126, 234, 0.2)',
                      transition: 'all 0.2s ease',
                      '&:hover': { bgcolor: 'rgba(102, 126, 234, 0.15)' }
                    }}
                  >
                    <Avatar sx={{ mr: 3, bgcolor: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)', width: 48, height: 48, boxShadow: '0 4px 12px rgba(102, 126, 234, 0.3)' }}>
                      <AccountCircleIcon />
                    </Avatar>
                    <Box sx={{ flexGrow: 1 }}>
                      <Typography variant="body1" sx={{ fontWeight: 600, color: 'white' }}>
                        System loaded successfully
                      </Typography>
                      <Typography variant="caption" sx={{ color: 'rgba(255, 255, 255, 0.5)' }}>
                        Just now
                      </Typography>
                    </Box>
                  </Box>
                  {stats.projects > 0 && (
                    <Box
                      sx={{
                        display: 'flex',
                        alignItems: 'center',
                        p: 3,
                        bgcolor: 'rgba(237, 108, 2, 0.1)',
                        borderRadius: 2,
                        border: '1px solid rgba(237, 108, 2, 0.2)',
                        transition: 'all 0.2s ease',
                        '&:hover': { bgcolor: 'rgba(237, 108, 2, 0.15)' }
                      }}
                    >
                      <Avatar sx={{ mr: 3, bgcolor: 'linear-gradient(135deg, #ed6c02 0%, #e65100 100%)', width: 48, height: 48, boxShadow: '0 4px 12px rgba(237, 108, 2, 0.3)' }}>
                        <AssignmentIcon />
                      </Avatar>
                      <Box sx={{ flexGrow: 1 }}>
                        <Typography variant="body1" sx={{ fontWeight: 600, color: 'white' }}>
                          {stats.projects} project{stats.projects !== 1 ? 's' : ''} available
                        </Typography>
                        <Typography variant="caption" sx={{ color: 'rgba(255, 255, 255, 0.5)' }}>
                          View in Projects tab
                        </Typography>
                      </Box>
                    </Box>
                  )}
                  {stats.tasks > 0 && (
                    <Box
                      sx={{
                        display: 'flex',
                        alignItems: 'center',
                        p: 3,
                        bgcolor: 'rgba(156, 39, 176, 0.1)',
                        borderRadius: 2,
                        border: '1px solid rgba(156, 39, 176, 0.2)',
                        transition: 'all 0.2s ease',
                        '&:hover': { bgcolor: 'rgba(156, 39, 176, 0.15)' }
                      }}
                    >
                      <Avatar sx={{ mr: 3, bgcolor: 'linear-gradient(135deg, #9c27b0 0%, #7b1fa2 100%)', width: 48, height: 48, boxShadow: '0 4px 12px rgba(156, 39, 176, 0.3)' }}>
                        <ScheduleIcon />
                      </Avatar>
                      <Box sx={{ flexGrow: 1 }}>
                        <Typography variant="body1" sx={{ fontWeight: 600, color: 'white' }}>
                          {stats.tasks} task{stats.tasks !== 1 ? 's' : ''} available
                        </Typography>
                        <Typography variant="caption" sx={{ color: 'rgba(255, 255, 255, 0.5)' }}>
                          View in Tasks tab
                        </Typography>
                      </Box>
                    </Box>
                  )}
                </>
              )}
            </Box>
          </Paper>
        </Grid>
        <Grid item xs={12} md={4}>
          <Paper sx={{ p: 4, height: '100%', background: 'rgba(255, 255, 255, 0.02)', border: '1px solid rgba(255, 255, 255, 0.1)', backdropFilter: 'blur(10px)' }}>
            <Typography variant="h6" sx={{ fontWeight: 700, mb: 4, color: 'white', fontSize: '1.25rem' }}>
              Profile Information
            </Typography>
            <Box sx={{ display: 'flex', flexDirection: 'column', alignItems: 'center', mb: 4 }}>
              <Avatar
                sx={{ 
                  width: 96, 
                  height: 96, 
                  mb: 3, 
                  bgcolor: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
                  fontSize: 36,
                  boxShadow: '0 8px 24px rgba(102, 126, 234, 0.4)'
                }}
              >
                {user?.name?.charAt(0) || 'U'}
              </Avatar>
              <Typography variant="h6" sx={{ fontWeight: 700, color: 'white', fontSize: '1.25rem' }}>
                {user?.name || 'User'}
              </Typography>
              <Chip
                label={user?.role || 'Role'}
                size="small"
                sx={{ 
                  mt: 2,
                  bgcolor: 'rgba(102, 126, 234, 0.2)',
                  color: '#a5b4fc',
                  border: '1px solid rgba(102, 126, 234, 0.3)',
                  fontWeight: 500
                }}
              />
            </Box>
            <Box sx={{ display: 'flex', flexDirection: 'column', gap: 3 }}>
              <Box>
                <Typography variant="caption" sx={{ color: 'rgba(255, 255, 255, 0.5)', fontWeight: 500, mb: 0.5, display: 'block' }}>
                  Email
                </Typography>
                <Typography variant="body2" sx={{ fontWeight: 600, color: 'white' }}>
                  {user?.email || 'N/A'}
                </Typography>
              </Box>
              <Box>
                <Typography variant="caption" sx={{ color: 'rgba(255, 255, 255, 0.5)', fontWeight: 500, mb: 0.5, display: 'block' }}>
                  User ID
                </Typography>
                <Typography variant="body2" sx={{ fontWeight: 600, color: 'white' }}>
                  {user?.userId || 'N/A'}
                </Typography>
              </Box>
              <Box>
                <Typography variant="caption" sx={{ color: 'rgba(255, 255, 255, 0.5)', fontWeight: 500, mb: 0.5, display: 'block' }}>
                  Department
                </Typography>
                <Typography variant="body2" sx={{ fontWeight: 600, color: 'white' }}>
                  {user?.department || 'N/A'}
                </Typography>
              </Box>
            </Box>
          </Paper>
        </Grid>
      </Grid>
    </Box>
  );
};

export default Dashboard;
