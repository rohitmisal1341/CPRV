import api from './axios';

export const clientDashboardService = {
  getClientDashboard: async (clientId) => {
    const response = await api.get(`/client-dashboard/${clientId}`);
    return response.data;
  },

  getClientProjects: async (clientId) => {
    const response = await api.get(`/client-dashboard/${clientId}/projects`);
    return response.data;
  },

  getClientReport: async (clientId) => {
    const response = await api.get(`/client-dashboard/${clientId}/report`);
    return response.data;
  }
};
