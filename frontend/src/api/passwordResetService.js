import api from './axios';

export const passwordResetService = {
  requestPasswordReset: async (email) => {
    const response = await api.post('/password-reset/request', { email });
    return response.data;
  },

  confirmPasswordReset: async (token, newPassword) => {
    const response = await api.post('/password-reset/confirm', { token, newPassword });
    return response.data;
  }
};
