import api from './axios';

export const timeLogService = {
  createTimeLog: async (timeLogData) => {
    const response = await api.post('/time-logs', timeLogData);
    return response.data;
  },

  stopTimeLog: async (timeLogId) => {
    const response = await api.post(`/time-logs/${timeLogId}/stop`);
    return response.data;
  },

  getTimeLogsByTask: async (taskId) => {
    const response = await api.get(`/time-logs/task/${taskId}`);
    return response.data;
  },

  getTimeLogsByUser: async (userId) => {
    const response = await api.get(`/time-logs/user/${userId}`);
    return response.data;
  },

  deleteTimeLog: async (timeLogId) => {
    const response = await api.delete(`/time-logs/${timeLogId}`);
    return response.data;
  }
};
