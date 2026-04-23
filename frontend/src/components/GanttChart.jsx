import React from 'react';
import {
  Box,
  Paper,
  Typography,
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableHead,
  TableRow,
  Chip
} from '@mui/material';
import {
  CalendarToday as CalendarIcon
} from '@mui/icons-material';

const GanttChart = ({ projects }) => {
  const getDaysBetween = (startDate, endDate) => {
    if (!startDate || !endDate) return 0;
    const start = new Date(startDate);
    const end = new Date(endDate);
    const diffTime = Math.abs(end - start);
    const diffDays = Math.ceil(diffTime / (1000 * 60 * 60 * 24));
    return diffDays;
  };

  const getProgressBarWidth = (startDate, endDate, totalDays) => {
    const duration = getDaysBetween(startDate, endDate);
    if (totalDays === 0 || duration === 0) return 0;
    return Math.min((duration / totalDays) * 100, 100);
  };

  const getProgressBarOffset = (startDate, earliestDate, totalDays) => {
    if (!startDate || !earliestDate || totalDays === 0) return 0;
    const start = new Date(startDate);
    const earliest = new Date(earliestDate);
    const diffTime = Math.abs(start - earliest);
    const diffDays = Math.ceil(diffTime / (1000 * 60 * 60 * 24));
    return Math.min((diffDays / totalDays) * 100, 100);
  };

  const getEarliestDate = () => {
    if (!projects || projects.length === 0) return null;
    const dates = projects
      .map(p => p.startDate)
      .filter(d => d);
    if (dates.length === 0) return null;
    return new Date(Math.min(...dates.map(d => new Date(d))));
  };

  const getLatestDate = () => {
    if (!projects || projects.length === 0) return null;
    const dates = projects
      .map(p => p.endDate)
      .filter(d => d);
    if (dates.length === 0) return null;
    return new Date(Math.max(...dates.map(d => new Date(d))));
  };

  const earliestDate = getEarliestDate();
  const latestDate = getLatestDate();
  const totalDays = earliestDate && latestDate ? getDaysBetween(earliestDate, latestDate) : 1;

  const getStatusColor = (status) => {
    switch (status) {
      case 'ACTIVE': return '#1976d2';
      case 'COMPLETED': return '#2e7d32';
      case 'ON_HOLD': return '#ed6c02';
      case 'CANCELLED': return '#d32f2f';
      default: return '#757575';
    }
  };

  if (!projects || projects.length === 0) {
    return (
      <Paper sx={{ p: 3, textAlign: 'center' }}>
        <Typography variant="body2" color="text.secondary">
          No projects to display
        </Typography>
      </Paper>
    );
  }

  return (
    <Paper sx={{ p: 3 }}>
      <Typography variant="h6" component="div" sx={{ fontWeight: 'bold', mb: 3, display: 'flex', alignItems: 'center', gap: 1 }}>
        <CalendarIcon />
        Project Timeline (Gantt Chart)
      </Typography>

      <TableContainer>
        <Table size="small">
          <TableHead>
            <TableRow>
              <TableCell sx={{ fontWeight: 'bold' }}>Project</TableCell>
              <TableCell sx={{ fontWeight: 'bold' }}>Duration</TableCell>
              <TableCell sx={{ fontWeight: 'bold' }}>Timeline</TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {projects.map((project) => {
              const duration = getDaysBetween(project.startDate, project.endDate);
              const barWidth = getProgressBarWidth(project.startDate, project.endDate, totalDays);
              const barOffset = getProgressBarOffset(project.startDate, earliestDate, totalDays);
              const barColor = getStatusColor(project.status);

              return (
                <TableRow key={project.id}>
                  <TableCell>
                    <Box>
                      <Typography variant="body2" sx={{ fontWeight: 500 }}>
                        {project.name}
                      </Typography>
                      <Chip
                        label={project.status}
                        size="small"
                        sx={{
                          backgroundColor: barColor,
                          color: 'white',
                          mt: 0.5,
                          fontSize: '0.7rem',
                          height: 20
                        }}
                      />
                    </Box>
                  </TableCell>
                  <TableCell>
                    <Typography variant="body2">
                      {duration} days
                    </Typography>
                  </TableCell>
                  <TableCell>
                    <Box sx={{ position: 'relative', height: 30 }}>
                      <Box
                        sx={{
                          position: 'absolute',
                          left: `${barOffset}%`,
                          width: `${barWidth}%`,
                          height: 24,
                          backgroundColor: barColor,
                          borderRadius: 1,
                          display: 'flex',
                          alignItems: 'center',
                          justifyContent: 'center',
                          transition: 'all 0.3s ease',
                          '&:hover': {
                            height: 28,
                            boxShadow: 2
                          }
                        }}
                      />
                    </Box>
                  </TableCell>
                </TableRow>
              );
            })}
          </TableBody>
        </Table>
      </TableContainer>

      <Box sx={{ mt: 2, display: 'flex', gap: 2, flexWrap: 'wrap' }}>
        {['ACTIVE', 'COMPLETED', 'ON_HOLD', 'CANCELLED'].map((status) => (
          <Box key={status} sx={{ display: 'flex', alignItems: 'center', gap: 0.5 }}>
            <Box
              sx={{
                width: 12,
                height: 12,
                backgroundColor: getStatusColor(status),
                borderRadius: '50%'
              }}
            />
            <Typography variant="caption">{status}</Typography>
          </Box>
        ))}
      </Box>
    </Paper>
  );
};

export default GanttChart;
