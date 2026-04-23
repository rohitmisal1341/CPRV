import React, { useState, useEffect } from 'react';
import { taskService } from '../api/taskService';
import {
  Box,
  Paper,
  Typography,
  Grid,
  Card,
  CardContent,
  Chip,
  IconButton,
  Menu,
  MenuItem
} from '@mui/material';
import {
  DragDropContext,
  Droppable,
  Draggable
} from '@hello-pangea/dnd';
import {
  MoreVert as MoreVertIcon,
  Assignment as AssignmentIcon,
  Person as PersonIcon,
  CalendarToday as CalendarIcon,
  Flag as FlagIcon
} from '@mui/icons-material';

const KanbanBoard = ({ tasks, onTaskUpdate }) => {
  const [columns, setColumns] = useState({
    TODO: [],
    IN_PROGRESS: [],
    COMPLETED: [],
    ON_HOLD: []
  });
  const [anchorEl, setAnchorEl] = useState(null);
  const [selectedTask, setSelectedTask] = useState(null);

  useEffect(() => {
    organizeTasksByStatus();
  }, [tasks]);

  const organizeTasksByStatus = () => {
    const organized = {
      TODO: tasks.filter(t => t.status === 'TODO'),
      IN_PROGRESS: tasks.filter(t => t.status === 'IN_PROGRESS'),
      COMPLETED: tasks.filter(t => t.status === 'COMPLETED'),
      ON_HOLD: tasks.filter(t => t.status === 'ON_HOLD')
    };
    setColumns(organized);
  };

  const onDragEnd = (result) => {
    const { source, destination, draggableId } = result;

    if (!destination) return;

    if (source.droppableId === destination.droppableId) return;

    const task = tasks.find(t => t.id === parseInt(draggableId));
    if (task) {
      const newStatus = destination.droppableId;
      onTaskUpdate(task.id, { status: newStatus });
    }
  };

  const handleMenuOpen = (event, task) => {
    setAnchorEl(event.currentTarget);
    setSelectedTask(task);
  };

  const handleMenuClose = () => {
    setAnchorEl(null);
    setSelectedTask(null);
  };

  const handleStatusChange = (status) => {
    if (selectedTask) {
      onTaskUpdate(selectedTask.id, { status });
    }
    handleMenuClose();
  };

  const getPriorityColor = (priority) => {
    switch (priority) {
      case 'HIGH': return 'error';
      case 'MEDIUM': return 'warning';
      case 'LOW': return 'info';
      default: return 'default';
    }
  };

  const getColumnColor = (status) => {
    switch (status) {
      case 'TODO': return '#e3f2fd';
      case 'IN_PROGRESS': return '#fff3e0';
      case 'COMPLETED': return '#e8f5e9';
      case 'ON_HOLD': return '#fce4ec';
      default: return '#f5f5f5';
    }
  };

  return (
    <Box>
      <DragDropContext onDragEnd={onDragEnd}>
        <Grid container spacing={2}>
          {Object.entries(columns).map(([status, tasks]) => (
            <Grid item xs={12} md={3} key={status}>
              <Paper
                sx={{
                  p: 2,
                  minHeight: 500,
                  backgroundColor: getColumnColor(status),
                  borderRadius: 2
                }}
              >
                <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', mb: 2 }}>
                  <Typography variant="h6" sx={{ fontWeight: 'bold', textTransform: 'uppercase' }}>
                    {status.replace('_', ' ')}
                  </Typography>
                  <Chip label={tasks.length} size="small" />
                </Box>

                <Droppable droppableId={status}>
                  {(provided, snapshot) => (
                    <Box
                      ref={provided.innerRef}
                      {...provided.droppableProps}
                      sx={{
                        minHeight: 400,
                        backgroundColor: snapshot.isDraggingOver ? 'rgba(0,0,0,0.05)' : 'transparent',
                        borderRadius: 1,
                        p: 1
                      }}
                    >
                      {tasks.map((task, index) => (
                        <Draggable key={task.id} draggableId={task.id.toString()} index={index}>
                          {(provided, snapshot) => (
                            <Card
                              ref={provided.innerRef}
                              {...provided.draggableProps}
                              {...provided.dragHandleProps}
                              sx={{
                                mb: 2,
                                cursor: 'grab',
                                boxShadow: snapshot.isDragging ? 4 : 1,
                                transform: snapshot.isDragging ? 'rotate(3deg)' : 'none'
                              }}
                            >
                              <CardContent sx={{ p: 2, '&:last-child': { pb: 2 } }}>
                                <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'flex-start', mb: 1 }}>
                                  <Box sx={{ display: 'flex', alignItems: 'center', gap: 1, flexGrow: 1 }}>
                                    <AssignmentIcon fontSize="small" color="primary" />
                                    <Typography variant="body2" sx={{ fontWeight: 500 }}>
                                      {task.title}
                                    </Typography>
                                  </Box>
                                  <IconButton
                                    size="small"
                                    onClick={(e) => handleMenuOpen(e, task)}
                                  >
                                    <MoreVertIcon fontSize="small" />
                                  </IconButton>
                                </Box>

                                <Box sx={{ display: 'flex', flexDirection: 'column', gap: 0.5, mt: 1 }}>
                                  {task.assignedTo && (
                                    <Box sx={{ display: 'flex', alignItems: 'center', gap: 0.5 }}>
                                      <PersonIcon fontSize="small" sx={{ fontSize: 14 }} color="action" />
                                      <Typography variant="caption" color="text.secondary">
                                        {task.assignedTo}
                                      </Typography>
                                    </Box>
                                  )}

                                  {task.dueDate && (
                                    <Box sx={{ display: 'flex', alignItems: 'center', gap: 0.5 }}>
                                      <CalendarIcon fontSize="small" sx={{ fontSize: 14 }} color="action" />
                                      <Typography variant="caption" color="text.secondary">
                                        {task.dueDate}
                                      </Typography>
                                    </Box>
                                  )}

                                  <Box sx={{ display: 'flex', alignItems: 'center', gap: 0.5 }}>
                                    <FlagIcon fontSize="small" sx={{ fontSize: 14 }} color="action" />
                                    <Chip
                                      label={task.priority}
                                      color={getPriorityColor(task.priority)}
                                      size="small"
                                      sx={{ height: 20, fontSize: '0.7rem' }}
                                    />
                                  </Box>
                                </Box>
                              </CardContent>
                            </Card>
                          )}
                        </Draggable>
                      ))}
                      {provided.placeholder}
                    </Box>
                  )}
                </Droppable>
              </Paper>
            </Grid>
          ))}
        </Grid>
      </DragDropContext>

      <Menu
        anchorEl={anchorEl}
        open={Boolean(anchorEl)}
        onClose={handleMenuClose}
      >
        <MenuItem onClick={() => handleStatusChange('TODO')}>Move to TODO</MenuItem>
        <MenuItem onClick={() => handleStatusChange('IN_PROGRESS')}>Move to In Progress</MenuItem>
        <MenuItem onClick={() => handleStatusChange('COMPLETED')}>Move to Completed</MenuItem>
        <MenuItem onClick={() => handleStatusChange('ON_HOLD')}>Move to On Hold</MenuItem>
      </Menu>
    </Box>
  );
};

export default KanbanBoard;
