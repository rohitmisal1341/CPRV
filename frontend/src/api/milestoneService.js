import api from './axios';

export const milestoneService = {
  createMilestone: async (milestoneData) => {
    const response = await api.post('/milestones', milestoneData);
    return response.data;
  },

  getMilestonesByProject: async (projectId) => {
    const response = await api.get(`/milestones/project/${projectId}`);
    return response.data;
  },

  updateMilestoneStatus: async (milestoneId, status) => {
    const response = await api.put(`/milestones/${milestoneId}/status`, null, {
      params: { status }
    });
    return response.data;
  },

  deleteMilestone: async (milestoneId) => {
    const response = await api.delete(`/milestones/${milestoneId}`);
    return response.data;
  }
};
