import api from './axios';

export const resourceAllocationService = {
  getAllAllocations: async () => {
    const response = await api.get('/resource-allocations');
    return response.data;
  },

  getAllocationById: async (id) => {
    const response = await api.get(`/resource-allocations/${id}`);
    return response.data;
  },

  createAllocation: async (allocationData) => {
    const response = await api.post('/resource-allocations', allocationData);
    return response.data;
  },

  updateAllocation: async (id, allocationData) => {
    const response = await api.put(`/resource-allocations/${id}`, allocationData);
    return response.data;
  },

  deleteAllocation: async (id) => {
    const response = await api.delete(`/resource-allocations/${id}`);
    return response.data;
  },

  getAllocationsByProject: async (projectId) => {
    const response = await api.get(`/resource-allocations/project/${projectId}`);
    return response.data;
  },

  getAllocationsByUser: async (userId) => {
    const response = await api.get(`/resource-allocations/user/${userId}`);
    return response.data;
  }
};
