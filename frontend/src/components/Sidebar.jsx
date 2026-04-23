import React from 'react';
import { useNavigate, useLocation } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { useTheme } from '../context/ThemeContext';
import {
  Drawer,
  List,
  ListItem,
  ListItemButton,
  ListItemIcon,
  ListItemText,
  Toolbar,
  Typography,
  Box,
  Avatar,
  IconButton,
  Chip
} from '@mui/material';
import {
  Dashboard as DashboardIcon,
  People as PeopleIcon,
  Business as BusinessIcon,
  Assignment as AssignmentIcon,
  Person as PersonIcon,
  Schedule as ScheduleIcon,
  Assessment as AssessmentIcon,
  Logout as LogoutIcon,
  AccountCircle as AccountCircleIcon,
  Brightness4 as Brightness4Icon,
  Brightness7 as Brightness7Icon,
  Folder as FolderIcon,
  BusinessCenter as BusinessCenterIcon,
  CalendarMonth as CalendarMonthIcon
} from '@mui/icons-material';

const drawerWidth = 240;

const Sidebar = () => {
  const navigate = useNavigate();
  const location = useLocation();
  const { user, logout } = useAuth();
  const { darkMode, toggleDarkMode } = useTheme();

  const allMenuItems = [
    { text: 'Dashboard', icon: <DashboardIcon />, path: '/dashboard', roles: ['ADMIN', 'MANAGER', 'DEVELOPER', 'CLIENT'] },
    { text: 'Users', icon: <PersonIcon />, path: '/users', roles: ['ADMIN', 'MANAGER'] },
    { text: 'Clients', icon: <BusinessIcon />, path: '/clients', roles: ['ADMIN', 'MANAGER'] },
    { text: 'Projects', icon: <AssignmentIcon />, path: '/projects', roles: ['ADMIN', 'MANAGER', 'DEVELOPER', 'CLIENT'] },
    { text: 'Tasks', icon: <ScheduleIcon />, path: '/tasks', roles: ['ADMIN', 'MANAGER', 'DEVELOPER', 'CLIENT'] },
    { text: 'Resources', icon: <PeopleIcon />, path: '/resource-allocations', roles: ['ADMIN', 'MANAGER', 'DEVELOPER'] },
    { text: 'Client Dashboard', icon: <AssessmentIcon />, path: '/client-dashboard', roles: ['ADMIN', 'MANAGER', 'CLIENT'] },
    { text: 'Profile', icon: <AccountCircleIcon />, path: '/profile', roles: ['ADMIN', 'MANAGER', 'DEVELOPER', 'CLIENT'] },
    { text: 'Project Templates', icon: <FolderIcon />, path: '/project-templates', roles: ['ADMIN', 'MANAGER'] },
    { text: 'Client Portal', icon: <BusinessCenterIcon />, path: '/client-portal', roles: ['ADMIN', 'MANAGER', 'DEVELOPER', 'CLIENT'] },
    { text: 'Calendar', icon: <CalendarMonthIcon />, path: '/calendar', roles: ['ADMIN', 'MANAGER', 'DEVELOPER', 'CLIENT'] },
  ];

  const menuItems = allMenuItems.filter(item => item.roles.includes(user?.role));

  return (
    <Drawer
      variant="permanent"
      sx={{
        width: drawerWidth,
        flexShrink: 0,
        '& .MuiDrawer-paper': {
          width: drawerWidth,
          boxSizing: 'border-box',
          background: 'linear-gradient(180deg, #0f172a 0%, #1e293b 50%, #334155 100%)',
          color: 'white',
          borderRight: '1px solid rgba(255, 255, 255, 0.1)',
        },
      }}
    >
      <Toolbar />
      <Box sx={{ p: 3, textAlign: 'center', borderBottom: '1px solid rgba(255, 255, 255, 0.1)' }}>
        <Avatar 
          sx={{ 
            width: 72, 
            height: 72, 
            margin: '0 auto', 
            mb: 2, 
            bgcolor: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
            boxShadow: '0 4px 12px rgba(102, 126, 234, 0.4)',
            fontSize: '2rem',
            fontWeight: 'bold'
          }}
        >
          {user?.name?.charAt(0) || 'U'}
        </Avatar>
        <Typography variant="h6" sx={{ fontWeight: 700, fontSize: '1.1rem', mb: 0.5 }}>
          {user?.name || 'User'}
        </Typography>
        <Chip 
          label={user?.role || 'Role'} 
          size="small"
          sx={{ 
            bgcolor: 'rgba(102, 126, 234, 0.2)',
            color: '#a5b4fc',
            fontWeight: 500,
            fontSize: '0.75rem',
            border: '1px solid rgba(102, 126, 234, 0.3)'
          }}
        />
      </Box>
      <List sx={{ px: 2, py: 3 }}>
        {menuItems.map((item) => (
          <ListItem key={item.text} disablePadding sx={{ mb: 0.5 }}>
            <ListItemButton
              onClick={() => navigate(item.path)}
              sx={{
                borderRadius: 1.5,
                py: 1.5,
                px: 2,
                bgcolor: location.pathname === item.path ? 'rgba(102, 126, 234, 0.2)' : 'transparent',
                color: location.pathname === item.path ? '#a5b4fc' : 'rgba(255, 255, 255, 0.7)',
                border: location.pathname === item.path ? '1px solid rgba(102, 126, 234, 0.3)' : '1px solid transparent',
                transition: 'all 0.2s ease',
                minHeight: 48,
                '&:hover': {
                  bgcolor: 'rgba(255, 255, 255, 0.08)',
                  color: 'white',
                  transform: 'translateX(4px)',
                },
                '&:active': {
                  transform: 'translateX(2px)',
                  bgcolor: 'rgba(255, 255, 255, 0.12)',
                },
              }}
            >
              <ListItemIcon sx={{ 
                color: location.pathname === item.path ? '#667eea' : 'rgba(255, 255, 255, 0.5)',
                minWidth: 40
              }}>
                {item.icon}
              </ListItemIcon>
              <ListItemText 
                primary={item.text} 
                sx={{ 
                  '& .MuiTypography-root': {
                    fontWeight: location.pathname === item.path ? 600 : 400,
                    fontSize: '0.9rem'
                  }
                }}
              />
            </ListItemButton>
          </ListItem>
        ))}
      </List>
      <Box sx={{ mt: 'auto', px: 2, pb: 2 }}>
        <ListItem disablePadding>
          <IconButton
            onClick={toggleDarkMode}
            sx={{
              borderRadius: 1.5,
              width: '100%',
              justifyContent: 'flex-start',
              py: 1.5,
              px: 2,
              minHeight: 48,
              bgcolor: 'rgba(255, 255, 255, 0.05)',
              border: '1px solid rgba(255, 255, 255, 0.1)',
              transition: 'all 0.2s ease',
              '&:hover': {
                bgcolor: 'rgba(255, 255, 255, 0.1)',
              },
              '&:active': {
                bgcolor: 'rgba(255, 255, 255, 0.15)',
              },
            }}
          >
            {darkMode ? <Brightness7Icon sx={{ mr: 2, color: '#fbbf24' }} /> : <Brightness4Icon sx={{ mr: 2, color: '#fbbf24' }} />}
            <ListItemText 
              primary={darkMode ? 'Light Mode' : 'Dark Mode'} 
              sx={{ 
                color: 'rgba(255, 255, 255, 0.7)',
                '& .MuiTypography-root': { fontSize: '0.85rem' }
              }} 
            />
          </IconButton>
        </ListItem>
        <ListItem disablePadding sx={{ mt: 1 }}>
          <ListItemButton
            onClick={logout}
            sx={{
              borderRadius: 1.5,
              py: 1.5,
              px: 2,
              minHeight: 48,
              bgcolor: 'rgba(239, 68, 68, 0.1)',
              border: '1px solid rgba(239, 68, 68, 0.2)',
              transition: 'all 0.2s ease',
              '&:hover': {
                bgcolor: 'rgba(239, 68, 68, 0.2)',
              },
              '&:active': {
                bgcolor: 'rgba(239, 68, 68, 0.3)',
              },
            }}
          >
            <ListItemIcon sx={{ color: '#ef4444', minWidth: 40 }}>
              <LogoutIcon />
            </ListItemIcon>
            <ListItemText 
              primary="Logout" 
              sx={{ 
                color: '#ef4444',
                '& .MuiTypography-root': { 
                  fontWeight: 500,
                  fontSize: '0.9rem'
                }
              }} 
            />
          </ListItemButton>
        </ListItem>
      </Box>
    </Drawer>
  );
};

export default Sidebar;
