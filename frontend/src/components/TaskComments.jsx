import React, { useState, useEffect } from 'react';
import { taskCommentService } from '../api/taskCommentService';
import {
  Box,
  Typography,
  TextField,
  Button,
  List,
  ListItem,
  ListItemText,
  Avatar,
  IconButton,
  Paper,
  Dialog,
  DialogTitle,
  DialogContent,
  DialogActions
} from '@mui/material';
import {
  Send as SendIcon,
  Delete as DeleteIcon,
  Comment as CommentIcon
} from '@mui/icons-material';

const TaskComments = ({ taskId, userId }) => {
  const [comments, setComments] = useState([]);
  const [newComment, setNewComment] = useState('');
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    loadComments();
  }, [taskId]);

  const loadComments = async () => {
    try {
      const data = await taskCommentService.getCommentsByTask(taskId);
      setComments(data);
    } catch (error) {
      console.error('Error loading comments:', error);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!newComment.trim()) return;

    setLoading(true);
    try {
      await taskCommentService.createComment({
        taskId: taskId,
        comment: newComment
      });
      setNewComment('');
      loadComments();
    } catch (error) {
      console.error('Error creating comment:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleDelete = async (commentId) => {
    try {
      await taskCommentService.deleteComment(commentId);
      loadComments();
    } catch (error) {
      console.error('Error deleting comment:', error);
    }
  };

  return (
    <Paper sx={{ p: 3, mt: 3 }}>
      <Typography variant="h6" component="div" sx={{ fontWeight: 'bold', mb: 2, display: 'flex', alignItems: 'center', gap: 1 }}>
        <CommentIcon />
        Comments ({comments.length})
      </Typography>
      
      <Box sx={{ display: 'flex', gap: 1, mb: 3 }}>
        <TextField
          fullWidth
          size="small"
          placeholder="Add a comment..."
          value={newComment}
          onChange={(e) => setNewComment(e.target.value)}
          onKeyPress={(e) => e.key === 'Enter' && handleSubmit(e)}
        />
        <Button
          variant="contained"
          onClick={handleSubmit}
          disabled={loading || !newComment.trim()}
          sx={{ minWidth: 'auto' }}
        >
          <SendIcon />
        </Button>
      </Box>

      <List sx={{ maxHeight: 300, overflow: 'auto' }}>
        {comments.length === 0 ? (
          <ListItem>
            <ListItemText primary="No comments yet. Be the first to comment!" sx={{ color: 'text.secondary', textAlign: 'center' }} />
          </ListItem>
        ) : (
          comments.map((comment) => (
            <ListItem
              key={comment.id}
              sx={{
                bgcolor: 'grey.50',
                borderRadius: 2,
                mb: 1,
                px: 2
              }}
              secondaryAction={
                <IconButton
                  edge="end"
                  onClick={() => handleDelete(comment.id)}
                  size="small"
                  color="error"
                >
                  <DeleteIcon />
                </IconButton>
              }
            >
              <Avatar sx={{ mr: 2, bgcolor: 'primary.main' }}>
                {comment.userName?.charAt(0) || 'U'}
              </Avatar>
              <ListItemText
                primary={comment.comment}
                secondary={`${comment.userName} • ${comment.createdAt}`}
                primaryTypographyProps={{ sx: { fontWeight: 500 } }}
              />
            </ListItem>
          ))
        )}
      </List>
    </Paper>
  );
};

export default TaskComments;
