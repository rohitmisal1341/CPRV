import React from 'react';
import { useNotification } from '../context/NotificationContext';
import { Snackbar, Alert, AlertTitle, Box } from '@mui/material';

const Notification = () => {
  const { notifications, removeNotification } = useNotification();

  return (
    <Box sx={{ position: 'fixed', top: 20, right: 20, zIndex: 9999 }}>
      {notifications.map((notification) => (
        <Snackbar
          key={notification.id}
          open={true}
          anchorOrigin={{ vertical: 'top', horizontal: 'right' }}
          sx={{ position: 'relative', mb: 1 }}
        >
          <Alert
            severity={notification.severity || 'info'}
            onClose={() => removeNotification(notification.id)}
            variant="filled"
            sx={{ minWidth: 300 }}
          >
            {notification.title && <AlertTitle>{notification.title}</AlertTitle>}
            {notification.message}
          </Alert>
        </Snackbar>
      ))}
    </Box>
  );
};

export default Notification;
