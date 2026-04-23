import api from './axios';

export const taskCommentService = {
  getCommentsByTask: async (taskId) => {
    const response = await api.get(`/task-comments/task/${taskId}`);
    return response.data;
  },

  getCommentsByUser: async (userId) => {
    const response = await api.get(`/task-comments/user/${userId}`);
    return response.data;
  },

  createComment: async (commentData) => {
    const response = await api.post('/task-comments', commentData);
    return response.data;
  },

  deleteComment: async (id) => {
    const response = await api.delete(`/task-comments/${id}`);
    return response.data;
  }
};
