import React from 'react';
import { Button, Menu, MenuItem } from '@mui/material';
import {
  Download as DownloadIcon,
  FileDownload as FileDownloadIcon
} from '@mui/icons-material';
import { exportToCSV, exportToJSON, printData } from '../utils/exportUtils';

const ExportButton = ({ data, filename, title }) => {
  const [anchorEl, setAnchorEl] = React.useState(null);
  const open = Boolean(anchorEl);

  const handleClick = (event) => {
    setAnchorEl(event.currentTarget);
  };

  const handleClose = () => {
    setAnchorEl(null);
  };

  const handleExportCSV = () => {
    exportToCSV(data, filename);
    handleClose();
  };

  const handleExportJSON = () => {
    exportToJSON(data, filename);
    handleClose();
  };

  const handlePrint = () => {
    printData(data, title);
    handleClose();
  };

  return (
    <>
      <Button
        variant="outlined"
        startIcon={<DownloadIcon />}
        onClick={handleClick}
        size="small"
      >
        Export
      </Button>
      <Menu
        anchorEl={anchorEl}
        open={open}
        onClose={handleClose}
        anchorOrigin={{
          vertical: 'bottom',
          horizontal: 'right',
        }}
        transformOrigin={{
          vertical: 'top',
          horizontal: 'right',
        }}
      >
        <MenuItem onClick={handleExportCSV}>
          <FileDownloadIcon sx={{ mr: 1 }} />
          Export as CSV
        </MenuItem>
        <MenuItem onClick={handleExportJSON}>
          <FileDownloadIcon sx={{ mr: 1 }} />
          Export as JSON
        </MenuItem>
        <MenuItem onClick={handlePrint}>
          <FileDownloadIcon sx={{ mr: 1 }} />
          Print
        </MenuItem>
      </Menu>
    </>
  );
};

export default ExportButton;
