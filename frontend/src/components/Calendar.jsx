import React, { useState, useEffect } from 'react';
import { Calendar, momentLocalizer } from 'react-big-calendar';
import moment from 'moment';
import 'react-big-calendar/lib/css/react-big-calendar.css';
import { taskService } from '../api/taskService';
import { projectService } from '../api/projectService';
import { milestoneService } from '../api/milestoneService';
import {
  Box,
  Paper,
  Typography,
  Chip,
  Dialog,
  DialogTitle,
  DialogContent,
  DialogActions,
  Button
} from '@mui/material';
import {
  Assignment as AssignmentIcon,
  Flag as FlagIcon,
  Event as EventIcon
} from '@mui/icons-material';

moment.locale('en-US');
const localizer = momentLocalizer(moment);

const CalendarView = () => {
  const [events, setEvents] = useState([]);
  const [selectedEvent, setSelectedEvent] = useState(null);
  const [open, setOpen] = useState(false);

  useEffect(() => {
    loadCalendarEvents();
  }, []);

  const loadCalendarEvents = async () => {
    try {
      const [tasks, projects, milestones] = await Promise.all([
        taskService.getAllTasks(),
        projectService.getAllProjects(),
        milestoneService.getMilestonesByProject(1) // Load all milestones
      ]);

      const taskEvents = tasks.map(task => ({
        title: `Task: ${task.title}`,
        start: new Date(task.dueDate),
        end: new Date(task.dueDate),
        allDay: true,
        type: 'task',
        priority: task.priority,
        status: task.status,
        color: task.priority === 'HIGH' ? '#f44336' : task.priority === 'MEDIUM' ? '#ff9800' : '#4caf50'
      }));

      const projectEvents = projects.map(project => ({
        title: `Project: ${project.name}`,
        start: new Date(project.startDate),
        end: new Date(project.endDate),
        allDay: false,
        type: 'project',
        status: project.status,
        color: project.status === 'ACTIVE' ? '#2196f3' : project.status === 'COMPLETED' ? '#4caf50' : '#ff9800'
      }));

      const milestoneEvents = milestones.map(milestone => ({
        title: `Milestone: ${milestone.name}`,
        start: new Date(milestone.dueDate),
        end: new Date(milestone.dueDate),
        allDay: true,
        type: 'milestone',
        status: milestone.status,
        color: milestone.status === 'COMPLETED' ? '#4caf50' : '#9c27b0'
      }));

      setEvents([...taskEvents, ...projectEvents, ...milestoneEvents]);
    } catch (error) {
      console.error('Error loading calendar events:', error);
    }
  };

  const handleSelectEvent = (event) => {
    setSelectedEvent(event);
    setOpen(true);
  };

  const eventStyleGetter = (event) => {
    const style = {
      backgroundColor: event.color,
      borderRadius: '4px',
      opacity: 0.8,
      border: '0px',
      color: 'white'
    };
    return {
      style
    };
  };

  return (
    <Box>
      <Typography variant="h4" sx={{ fontWeight: 'bold', mb: 3 }}>
        Calendar
      </Typography>

      <Paper sx={{ p: 3, borderRadius: 2, boxShadow: 3 }}>
        <Calendar
          localizer={localizer}
          events={events}
          startAccessor="start"
          endAccessor="end"
          style={{ height: 600 }}
          onSelectEvent={handleSelectEvent}
          eventPropGetter={eventStyleGetter}
          views={['month', 'week', 'day', 'agenda']}
          defaultView="month"
        />
      </Paper>

      <Dialog open={open} onClose={() => setOpen(false)} maxWidth="sm" fullWidth>
        <DialogTitle sx={{ bgcolor: 'primary.main', color: 'white' }}>
          Event Details
        </DialogTitle>
        <DialogContent sx={{ pt: 3 }}>
          {selectedEvent && (
            <Box>
              <Typography variant="h6" sx={{ fontWeight: 'bold', mb: 2 }}>
                {selectedEvent.title}
              </Typography>
              
              <Box sx={{ mb: 2 }}>
                <Typography variant="body2" sx={{ fontWeight: 500 }}>
                  Type:
                </Typography>
                <Chip 
                  label={selectedEvent.type} 
                  icon={selectedEvent.type === 'task' ? <AssignmentIcon fontSize="small" /> : 
                      selectedEvent.type === 'project' ? <EventIcon fontSize="small" /> : 
                      <FlagIcon fontSize="small" />}
                  size="small"
                  sx={{ mt: 0.5 }}
                />
              </Box>

              {selectedEvent.priority && (
                <Box sx={{ mb: 2 }}>
                  <Typography variant="body2" sx={{ fontWeight: 500 }}>
                    Priority:
                  </Typography>
                  <Chip 
                    label={selectedEvent.priority} 
                    color={selectedEvent.priority === 'HIGH' ? 'error' : 
                           selectedEvent.priority === 'MEDIUM' ? 'warning' : 'success'}
                    size="small"
                    sx={{ mt: 0.5 }}
                  />
                </Box>
              )}

              {selectedEvent.status && (
                <Box sx={{ mb: 2 }}>
                  <Typography variant="body2" sx={{ fontWeight: 500 }}>
                    Status:
                  </Typography>
                  <Chip 
                    label={selectedEvent.status} 
                    size="small"
                    sx={{ mt: 0.5 }}
                  />
                </Box>
              )}

              <Box sx={{ mb: 2 }}>
                <Typography variant="body2" sx={{ fontWeight: 500 }}>
                  Start Date:
                </Typography>
                <Typography variant="body2" color="text.secondary">
                  {moment(selectedEvent.start).format('MMMM DD, YYYY')}
                </Typography>
              </Box>

              {selectedEvent.end && selectedEvent.end !== selectedEvent.start && (
                <Box sx={{ mb: 2 }}>
                  <Typography variant="body2" sx={{ fontWeight: 500 }}>
                    End Date:
                  </Typography>
                  <Typography variant="body2" color="text.secondary">
                    {moment(selectedEvent.end).format('MMMM DD, YYYY')}
                  </Typography>
                </Box>
              )}
            </Box>
          )}
        </DialogContent>
        <DialogActions sx={{ p: 3 }}>
          <Button onClick={() => setOpen(false)}>Close</Button>
        </DialogActions>
      </Dialog>
    </Box>
  );
};

export default CalendarView;
