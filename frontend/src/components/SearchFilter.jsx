import React from 'react';
import {
  TextField,
  Box,
  MenuItem,
  Select,
  InputLabel,
  FormControl,
  Chip
} from '@mui/material';
import {
  Search as SearchIcon,
  FilterList as FilterIcon
} from '@mui/icons-material';

const SearchFilter = ({ searchValue, onSearchChange, filterValue, onFilterChange, filterOptions, filterLabel }) => {
  return (
    <Box sx={{ display: 'flex', gap: 2, mb: 3, flexWrap: 'wrap' }}>
      <TextField
        size="small"
        placeholder="Search..."
        value={searchValue}
        onChange={(e) => onSearchChange(e.target.value)}
        InputProps={{
          startAdornment: <SearchIcon sx={{ mr: 1, color: 'text.secondary' }} />,
          sx: { minWidth: 250 }
        }}
      />
      {filterOptions && (
        <FormControl size="small" sx={{ minWidth: 150 }}>
          <InputLabel>{filterLabel}</InputLabel>
          <Select
            value={filterValue}
            label={filterLabel}
            onChange={(e) => onFilterChange(e.target.value)}
            startAdornment={<FilterIcon sx={{ mr: 1, color: 'text.secondary' }} />}
          >
            <MenuItem value="">All</MenuItem>
            {filterOptions.map((option) => (
              <MenuItem key={option.value} value={option.value}>
                {option.label}
              </MenuItem>
            ))}
          </Select>
        </FormControl>
      )}
    </Box>
  );
};

export default SearchFilter;
