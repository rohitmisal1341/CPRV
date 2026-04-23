import api from './axios';

export const projectTemplateService = {
  createTemplate: async (templateData) => {
    const response = await api.post('/project-templates', templateData);
    return response.data;
  },

  getAllTemplates: async () => {
    const response = await api.get('/project-templates');
    return response.data;
  },

  getTemplateById: async (id) => {
    const response = await api.get(`/project-templates/${id}`);
    return response.data;
  },

  updateTemplate: async (id, templateData) => {
    const response = await api.put(`/project-templates/${id}`, templateData);
    return response.data;
  },

  deleteTemplate: async (id) => {
    const response = await api.delete(`/project-templates/${id}`);
    return response.data;
  }
};
