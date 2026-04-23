import React, { useState, useEffect } from 'react';
import { timeLogService } from '../api/timeLogService';
import { useAuth } from '../context/AuthContext';
import {
  Box,
  Typography,
  Button,
  List,
  ListItem,
  ListItemText,
  Paper,
  TextField,
  Dialog,
  DialogTitle,
  DialogContent,
  DialogActions
} from '@mui/material';
import {
  Timer as TimerIcon,
  PlayArrow as PlayIcon,
  Stop as StopIcon,
  Add as AddIcon,
  Delete as DeleteIcon
} from '@mui/icons-material';

const TimeTracking = ({ taskId }) => {
  const { user } = useAuth();
  const [timeLogs, setTimeLogs] = useState([]);
  const [open, setOpen] = useState(false);
  const [description, setDescription] = useState('');
  const [activeTimer, setActiveTimer] = useState(null);

  useEffect(() => {
    if (taskId) {
      loadTimeLogs();
    }
  }, [taskId]);

  const loadTimeLogs = async () => {
    try {
      const data = await timeLogService.getTimeLogsByTask(taskId);
      setTimeLogs(data);
      const active = data.find(log => !log.endTime);
      setActiveTimer(active || null);
    } catch (error) {
      console.error('Error loading time logs:', error);
    }
  };

  const handleStartTimer = async () => {
    try {
      await timeLogService.createTimeLog({
        taskId: taskId,
        userId: user.id,
        description: description || 'Time tracking'
      });
      setDescription('');
      loadTimeLogs();
    } catch (error) {
      console.error('Error starting timer:', error);
    }
  };

  const handleStopTimer = async (timeLogId) => {
    try {
      await timeLogService.stopTimeLog(timeLogId);
      loadTimeLogs();
    } catch (error) {
      console.error('Error stopping timer:', error);
    }
  };

  const handleDelete = async (timeLogId) => {
    try {
      await timeLogService.deleteTimeLog(timeLogId);
      loadTimeLogs();
    } catch (error) {
      console.error('Error deleting time log:', error);
    }
  };

  const formatDuration = (minutes) => {
    if (!minutes) return '0m';
    const hours = Math.floor(minutes / 60);
    const mins = minutes % 60;
    if (hours > 0) {
      return `${hours}h ${mins}m`;
    }
    return `${mins}m`;
  };

  const calculateTotalTime = () => {
    return timeLogs.reduce((total, log) => total + (log.durationMinutes || 0), 0);
  };

  return (
    <Paper sx={{ p: 3, mt: 3 }}>
      <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', mb: 3 }}>
        <Typography variant="h6" component="div" sx={{ fontWeight: 'bold', display: 'flex', alignItems: 'center', gap: 1 }}>
          <TimerIcon />
          Time Tracking
        </Typography>
        <Typography variant="body2" sx={{ fontWeight: 'bold' }}>
          Total: {formatDuration(calculateTotalTime())}
        </Typography>
      </Box>

      <Box sx={{ display: 'flex', gap: 2, mb: 3, alignItems: 'center' }}>
        <TextField
          fullWidth
          size="small"
          placeholder="What are you working on?"
          value={description}
          onChange={(e) => setDescription(e.target.value)}
          disabled={!!activeTimer}
        />
        {activeTimer ? (
          <Button
            variant="contained"
            color="error"
            startIcon={<StopIcon />}
            onClick={() => handleStopTimer(activeTimer.id)}
            sx={{ minWidth: 120 }}
          >
            Stop
          </Button>
        ) : (
          <Button
            variant="contained"
            color="success"
            startIcon={<PlayIcon />}
            onClick={handleStartTimer}
            disabled={!description}
            sx={{ minWidth: 120 }}
          >
            Start
          </Button>
        )}
      </Box>

      <List sx={{ maxHeight: 300, overflow: 'auto' }}>
        {timeLogs.length === 0 ? (
          <ListItem>
            <ListItemText primary="No time logs yet. Start tracking your time!" sx={{ color: 'text.secondary', textAlign: 'center' }} />
          </ListItem>
        ) : (
          timeLogs.map((log) => (
            <ListItem
              key={log.id}
              sx={{
                bgcolor: 'grey.50',
                borderRadius: 2,
                mb: 1,
                px: 2
              }}
              secondaryAction={
                !log.endTime ? null : (
                  <IconButton
                    edge="end"
                    onClick={() => handleDelete(log.id)}
                    size="small"
                    color="error"
                  >
                    <DeleteIcon />
                  </IconButton>
                )
              }
            >
              <ListItemText
                primary={
                  <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
                    <Typography variant="body2" sx={{ fontWeight: 500 }}>
                      {log.description}
                    </Typography>
                    <Typography variant="caption" sx={{ fontWeight: 'bold', color: log.endTime ? 'text.primary' : 'success.main' }}>
                      {log.endTime ? formatDuration(log.durationMinutes) : 'Running...'}
                    </Typography>
                  </Box>
                }
                secondary={
                  <Box sx={{ display: 'flex', justifyContent: 'space-between', mt: 0.5 }}>
                    <Typography variant="caption" color="text.secondary">
                      {new Date(log.startTime).toLocaleString()}
                    </Typography>
                    <Typography variant="caption" color="text.secondary">
                      {log.userName}
                    </Typography>
                  </Box>
                }
              />
            </ListItem>
          ))
        )}
      </List>
    </Paper>
  );
};

export default TimeTracking;
