import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import ForgotPassword from './ForgotPassword';
import {
  Container,
  Paper,
  TextField,
  Button,
  Typography,
  Box,
  Alert,
  Avatar,
  Grid,
  Link
} from '@mui/material';
import {
  LockOutlined as LockIcon,
  Email as EmailIcon
} from '@mui/icons-material';

const Login = () => {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState('');
  const [showForgotPassword, setShowForgotPassword] = useState(false);
  const { login } = useAuth();
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    try {
      await login(email, password);
      navigate('/dashboard');
    } catch (err) {
      setError('Invalid email or password');
    }
  };

  return (
    <Box
      sx={{
        minHeight: '100vh',
        background: 'linear-gradient(135deg, #0f172a 0%, #1e293b 50%, #334155 100%)',
        display: 'flex',
        alignItems: 'center',
        justifyContent: 'center',
        py: 4,
        position: 'relative',
        overflow: 'hidden',
        '&::before': {
          content: '""',
          position: 'absolute',
          top: 0,
          left: 0,
          right: 0,
          bottom: 0,
          background: 'radial-gradient(circle at 20% 50%, rgba(102, 126, 234, 0.15) 0%, transparent 50%), radial-gradient(circle at 80% 50%, rgba(118, 75, 162, 0.15) 0%, transparent 50%)',
          pointerEvents: 'none'
        }
      }}
    >
      <Container maxWidth="lg" sx={{ position: 'relative', zIndex: 1 }}>
        <Grid container spacing={6} alignItems="center">
          <Grid item xs={12} md={6}>
            <Box sx={{ color: 'white', textAlign: { xs: 'center', md: 'left' }, pl: { md: 4 } }}>
              <Box sx={{ display: 'flex', alignItems: 'center', gap: 2, mb: 4, justifyContent: { xs: 'center', md: 'flex-start' } }}>
                <Avatar 
                  sx={{ 
                    width: 64, 
                    height: 64, 
                    bgcolor: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
                    boxShadow: '0 8px 24px rgba(102, 126, 234, 0.4)'
                  }}
                >
                  <LockIcon sx={{ fontSize: 36 }} />
                </Avatar>
                <Typography variant="h3" component="h1" sx={{ fontWeight: 800, fontSize: '2.5rem', letterSpacing: '-0.5px' }}>
                  CPRV
                </Typography>
              </Box>
              <Typography variant="h4" sx={{ mb: 3, fontWeight: 600, opacity: 0.95, fontSize: '1.75rem' }}>
                Client Project Resource Management
              </Typography>
              <Typography variant="body1" sx={{ opacity: 0.7, maxWidth: 450, lineHeight: 1.8, fontSize: '1.05rem' }}>
                Streamline your project management with our comprehensive solution. 
                Manage users, clients, projects, tasks, and resources all in one place.
              </Typography>
              <Box sx={{ mt: 6, display: 'flex', gap: 3, justifyContent: { xs: 'center', md: 'flex-start' } }}>
                <Box sx={{ textAlign: 'center' }}>
                  <Typography variant="h4" sx={{ fontWeight: 700, color: '#667eea' }}>500+</Typography>
                  <Typography variant="body2" sx={{ opacity: 0.6, fontSize: '0.85rem' }}>Projects</Typography>
                </Box>
                <Box sx={{ textAlign: 'center' }}>
                  <Typography variant="h4" sx={{ fontWeight: 700, color: '#764ba2' }}>1000+</Typography>
                  <Typography variant="body2" sx={{ opacity: 0.6, fontSize: '0.85rem' }}>Users</Typography>
                </Box>
                <Box sx={{ textAlign: 'center' }}>
                  <Typography variant="h4" sx={{ fontWeight: 700, color: '#667eea' }}>99%</Typography>
                  <Typography variant="body2" sx={{ opacity: 0.6, fontSize: '0.85rem' }}>Uptime</Typography>
                </Box>
              </Box>
            </Box>
          </Grid>
          <Grid item xs={12} md={6}>
            {showForgotPassword ? (
              <ForgotPassword onBack={() => setShowForgotPassword(false)} />
            ) : (
              <Paper
                elevation={0}
                sx={{
                  p: 5,
                  borderRadius: 3,
                  background: 'rgba(255, 255, 255, 0.03)',
                  backdropFilter: 'blur(20px)',
                  border: '1px solid rgba(255, 255, 255, 0.1)',
                  boxShadow: '0 24px 48px rgba(0, 0, 0, 0.4)'
                }}
              >
                <Box sx={{ display: 'flex', flexDirection: 'column', alignItems: 'center', mb: 5 }}>
                  <Typography component="h1" variant="h4" sx={{ fontWeight: 700, color: 'white', mb: 1 }}>
                    Welcome Back
                  </Typography>
                  <Typography variant="body2" sx={{ color: 'rgba(255, 255, 255, 0.6)' }}>
                    Sign in to continue to your dashboard
                  </Typography>
                </Box>
                {error && <Alert severity="error" sx={{ mb: 3, bgcolor: 'rgba(239, 68, 68, 0.1)', color: '#ef4444', border: '1px solid rgba(239, 68, 68, 0.2)' }}>{error}</Alert>}
                <form onSubmit={handleSubmit}>
                  <TextField
                    fullWidth
                    label="Email Address"
                    type="email"
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                    margin="normal"
                    required
                    autoComplete="email"
                    autoFocus
                    InputProps={{
                      startAdornment: <EmailIcon sx={{ mr: 1.5, color: 'rgba(255, 255, 255, 0.5)' }} />,
                      sx: {
                        bgcolor: 'rgba(255, 255, 255, 0.05)',
                        borderRadius: 1.5,
                        '&:hover': { bgcolor: 'rgba(255, 255, 255, 0.08)' },
                        '&.Mui-focused': { bgcolor: 'rgba(255, 255, 255, 0.1)' },
                        color: 'white'
                      }
                    }}
                    sx={{ mb: 2.5 }}
                    InputLabelProps={{ sx: { color: 'rgba(255, 255, 255, 0.6)' } }}
                  />
                  <TextField
                    fullWidth
                    label="Password"
                    type="password"
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                    margin="normal"
                    required
                    autoComplete="current-password"
                    InputProps={{
                      startAdornment: <LockIcon sx={{ mr: 1.5, color: 'rgba(255, 255, 255, 0.5)' }} />,
                      sx: {
                        bgcolor: 'rgba(255, 255, 255, 0.05)',
                        borderRadius: 1.5,
                        '&:hover': { bgcolor: 'rgba(255, 255, 255, 0.08)' },
                        '&.Mui-focused': { bgcolor: 'rgba(255, 255, 255, 0.1)' },
                        color: 'white'
                      }
                    }}
                    sx={{ mb: 3 }}
                    InputLabelProps={{ sx: { color: 'rgba(255, 255, 255, 0.6)' } }}
                  />
                  <Button
                    type="submit"
                    fullWidth
                    variant="contained"
                    size="large"
                    sx={{
                      py: 1.75,
                      borderRadius: 1.5,
                      background: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)',
                      fontWeight: 600,
                      fontSize: '1rem',
                      textTransform: 'none',
                      boxShadow: '0 8px 24px rgba(102, 126, 234, 0.4)',
                      minHeight: 56,
                      '&:hover': {
                        background: 'linear-gradient(135deg, #5568d3 0%, #653a91 100%)',
                        boxShadow: '0 12px 32px rgba(102, 126, 234, 0.5)',
                        transform: 'translateY(-2px)'
                      },
                      '&:active': {
                        transform: 'translateY(0)',
                        boxShadow: '0 4px 16px rgba(102, 126, 234, 0.3)',
                      },
                      transition: 'all 0.3s ease'
                    }}
                  >
                    Sign In
                  </Button>
                  <Box sx={{ mt: 4, display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
                    <Link
                      component="button"
                      variant="body2"
                      onClick={() => navigate('/register')}
                      sx={{ 
                        color: 'rgba(255, 255, 255, 0.7)', 
                        fontWeight: 500, 
                        '&:hover': { color: '#667eea' },
                        '&:active': { color: '#5568d3' },
                        minHeight: 44,
                        py: 1
                      }}
                    >
                      Don't have an account? Sign Up
                    </Link>
                    <Link
                      component="button"
                      variant="body2"
                      onClick={() => setShowForgotPassword(true)}
                      sx={{ 
                        color: 'rgba(255, 255, 255, 0.7)', 
                        fontWeight: 500, 
                        '&:hover': { color: '#667eea' },
                        '&:active': { color: '#5568d3' },
                        minHeight: 44,
                        py: 1
                      }}
                    >
                      Forgot Password?
                    </Link>
                  </Box>
                </form>
              </Paper>
            )}
          </Grid>
        </Grid>
      </Container>
    </Box>
  );
};

export default Login;
