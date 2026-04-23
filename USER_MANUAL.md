# CPRV User Manual

## Table of Contents
1. [Introduction](#introduction)
2. [Getting Started](#getting-started)
3. [Dashboard](#dashboard)
4. [User Management](#user-management)
5. [Client Management](#client-management)
6. [Project Management](#project-management)
7. [Task Management](#task-management)
8. [Resource Allocation](#resource-allocation)
9. [Time Tracking](#time-tracking)
10. [Milestones](#milestones)
11. [Gantt Chart](#gantt-chart)
12. [Kanban Board](#kanban-board)
13. [Calendar](#calendar)
14. [File Management](#file-management)
15. [Task Comments](#task-comments)
16. [Project Templates](#project-templates)
17. [Client Portal](#client-portal)
18. [Profile Management](#profile-management)
19. [Reports & Export](#reports--export)
20. [Dark Mode](#dark-mode)

## Introduction

CPRV (Collaborative Project Resource Management) is a comprehensive project management system designed to help teams collaborate effectively on projects. This manual guides you through using all the features of the system.

## Getting Started

### Logging In
1. Navigate to the application URL (e.g., `http://localhost:5173`)
2. Enter your email address and password
3. Click the "Login" button
4. If you don't have an account, click "Register" to create one

### Forgot Password
If you forget your password:
1. Click the "Forgot Password?" link on the login page
2. Enter your registered email address
3. Check your email for password reset instructions
4. Follow the link in the email to reset your password

### User Roles
- **Admin**: Full system access, can manage users, projects, tasks, and all system settings
- **Manager**: Can create and manage projects, tasks, and resources
- **Developer**: Can view and work on assigned tasks, track time
- **Client**: Can view assigned projects and tasks, limited access

## Dashboard

The dashboard provides an overview of your projects and tasks.

### Key Metrics
- **Total Projects**: Number of projects you're involved in
- **Active Tasks**: Number of tasks currently in progress
- **Completed Tasks**: Number of tasks completed
- **Pending Tasks**: Number of tasks waiting to be started

### Visual Analytics
- **Project Status Distribution**: Pie chart showing project statuses
- **Task Priority Distribution**: Bar chart showing task priorities

### Recent Activity
View recent activities across the system to stay updated on project progress.

## User Management

### Viewing Users
1. Click "Users" in the sidebar
2. View a list of all users in the system
3. Use the search bar to find specific users
4. Use filters to view users by role or status

### Adding a New User
1. Click the "Add User" button
2. Fill in the user details:
   - User ID (unique identifier)
   - Name
   - Email
   - Password
   - Role (Admin, Manager, Developer, Client)
   - Department
   - Phone Number
3. Click "Create"

### Editing a User
1. Click the edit icon next to a user
2. Update the user information
3. Click "Save"

### Deleting a User
1. Click the delete icon next to a user
2. Confirm the deletion

## Client Management

### Viewing Clients
1. Click "Clients" in the sidebar
2. View all clients in the system
3. Search for specific clients

### Adding a New Client
1. Click the "Add Client" button
2. Enter client details:
   - Client ID
   - Name
   - Email
   - Phone
   - Address
3. Click "Create"

### Managing Client Information
- Edit client details by clicking the edit icon
- Delete clients by clicking the delete icon
- Export client list to CSV, JSON, or print

## Project Management

### Viewing Projects
1. Click "Projects" in the sidebar
2. View all projects with their status, timeline, and budget
3. Search for specific projects
4. Filter by status

### Creating a New Project
1. Click the "Add Project" button
2. Fill in project details:
   - Project ID
   - Name
   - Description
   - Client
   - Start Date
   - End Date
   - Budget
   - Status (Active, Completed, On Hold)
3. Click "Create"

### Managing Projects
- **View Files**: Click the expand icon to view project files
- **View Milestones**: See project milestones and their status
- **Edit Project**: Update project details
- **Delete Project**: Remove a project (requires confirmation)

### Project Gantt Chart
- View the Gantt chart at the top of the Projects page
- Visualize project timelines and durations
- See project status at a glance

## Task Management

### Viewing Tasks
1. Click "Tasks" in the sidebar
2. View all tasks with their priority, status, and due date
3. Switch between Table View and Kanban View using the toggle buttons

### Creating a New Task
1. Click the "Add Task" button
2. Fill in task details:
   - Task ID
   - Title
   - Description
   - Project
   - Assigned To
   - Priority (High, Medium, Low)
   - Status (Pending, In Progress, Completed)
   - Due Date
3. Click "Create"

### Kanban Board View
- Drag and drop tasks between columns to update status
- Columns: TODO, IN_PROGRESS, COMPLETED, ON_HOLD
- Click the menu icon on a task to manually change status
- Visualize task workflow and progress

### Managing Tasks
- **View Comments**: Click the expand icon to view task comments
- **Track Time**: Use the time tracking feature to log hours
- **Edit Task**: Update task details
- **Delete Task**: Remove a task

### Task Comments
1. Expand a task to view comments
2. Add new comments using the comment input
3. View comment history with timestamps

## Resource Allocation

### Viewing Resources
1. Click "Resources" in the sidebar
2. View all resource allocations
3. See which resources are assigned to which projects

### Allocating Resources
1. Click the "Add Allocation" button
2. Select the resource and project
3. Set allocation percentage
4. Specify the role
5. Click "Create"

### Managing Allocations
- Edit allocation details
- Remove allocations when no longer needed
- Export allocation data

## Time Tracking

### Tracking Time on Tasks
1. Expand a task to see the time tracking section
2. Enter what you're working on in the description field
3. Click "Start" to begin tracking
4. Click "Stop" to end tracking
5. View total time spent on each task

### Viewing Time Logs
- See all time entries for a task
- View total duration
- Delete time entries if needed

## Milestones

### Viewing Milestones
1. Expand a project to see its milestones
2. View milestone status and due dates

### Adding Milestones
1. Click the "Add Milestone" button
2. Fill in milestone details:
   - Name
   - Description
   - Status (Pending, In Progress, Completed)
   - Due Date
3. Click "Add Milestone"

### Managing Milestones
- Click the check icon to mark as completed
- Click the delete icon to remove a milestone
- View milestone count in the project header

## Gantt Chart

### Viewing the Gantt Chart
- The Gantt chart is displayed at the top of the Projects page
- Shows all projects as horizontal bars
- Color-coded by status

### Understanding the Chart
- **Bar Length**: Represents project duration
- **Bar Position**: Shows start and end dates
- **Colors**: Different colors for different statuses
- Hover over bars to see project details

## Kanban Board

### Using the Kanban Board
1. Click "Tasks" in the sidebar
2. Click the Kanban board icon (second icon in the toolbar)
3. Drag and drop tasks between columns
4. Tasks automatically update when moved

### Kanban Columns
- **TODO**: Tasks not yet started
- **IN_PROGRESS**: Tasks currently being worked on
- **COMPLETED**: Tasks finished
- **ON_HOLD**: Tasks paused or waiting

### Quick Status Change
- Click the menu icon on any task card
- Select the desired status from the menu

## Calendar

### Viewing the Calendar
1. Click "Calendar" in the sidebar
2. View tasks, projects, and milestones in a calendar format
3. Switch between Month, Week, Day, and Agenda views

### Calendar Events
- **Tasks**: Shown on their due date
- **Projects**: Shown across their date range
- **Milestones**: Shown on their due date

### Viewing Event Details
- Click on any event to see details
- View event type, priority, status, and dates
- Close the dialog to return to the calendar

## File Management

### Uploading Files
1. Expand a project to see the file upload section
2. Click "Choose File" or drag and drop files
3. Add a description (optional)
4. Click "Upload"

### Downloading Files
- Click the download icon next to any file
- Files are saved to your default download location

### Deleting Files
- Click the delete icon next to a file
- Confirm the deletion

## Task Comments

### Adding Comments
1. Expand a task to view comments
2. Type your comment in the input field
3. Click "Send" or press Enter

### Viewing Comments
- See all comments with timestamps
- View who wrote each comment
- Comments are ordered chronologically

## Project Templates

### Viewing Templates
1. Click "Project Templates" in the sidebar
2. View all available project templates
3. See template details and settings

### Creating a Template
1. Click "Create Template"
2. Fill in template details:
   - Template Name
   - Description
   - Default Status
   - Default Duration (Days)
   - Default Budget
   - Task Templates (JSON format)
3. Click "Create"

### Using Templates
- Templates can be used as starting points for new projects
- Pre-configure common project structures
- Ensure consistency across similar projects

## Client Portal

### Accessing the Client Portal
1. Click "Client Portal" in the sidebar
2. View your assigned projects and tasks
3. See project progress and task status

### Client Portal Features
- **My Projects**: View all projects assigned to you
- **Active Tasks**: See tasks currently assigned to you
- **Completed Tasks**: View finished tasks
- **Project Progress**: Visual progress bars for each project

## Profile Management

### Viewing Your Profile
1. Click "Profile" in the sidebar
2. View your account information
3. See your role and department

### Updating Profile
1. Click the edit icon
2. Update your information:
   - Name
   - Department
   - Phone Number
3. Click "Save"

### Changing Password
1. Click "Change Password" in the profile section
2. Enter your current password
3. Enter your new password
4. Click "Change Password"

## Reports & Export

### Exporting Data
1. Navigate to any page (Users, Clients, Projects, Tasks, Resources)
2. Click the "Export" button
3. Choose export format:
   - **CSV**: Export to spreadsheet-compatible format
   - **JSON**: Export to structured data format
   - **Print**: Print the current view

### Search and Filter
- Use the search bar to find specific items
- Apply filters to narrow down results
- Filters are available for status, priority, and other attributes

## Dark Mode

### Enabling Dark Mode
1. Look for the dark mode toggle in the sidebar
2. Click the moon icon to switch to dark mode
3. Click the sun icon to switch back to light mode

### Benefits of Dark Mode
- Reduced eye strain in low-light environments
- Battery saving on devices with OLED screens
- Personalized viewing experience

## Tips and Best Practices

### Project Management
- Create clear project descriptions
- Set realistic timelines
- Regularly update project status
- Use milestones to track progress

### Task Management
- Assign clear priorities
- Set appropriate due dates
- Use the Kanban board for workflow visualization
- Track time accurately for better estimates

### Collaboration
- Add comments to tasks for context
- Use file attachments for project documents
- Keep the calendar updated with important dates
- Regularly check notifications

### Security
- Use strong passwords
- Enable two-factor authentication if available
- Log out when finished working
- Report any suspicious activity

## Troubleshooting

### Common Issues

**Can't log in**
- Check your email and password
- Ensure your account is active
- Contact admin if you've forgotten your password

**Tasks not saving**
- Ensure all required fields are filled
- Check your internet connection
- Try refreshing the page

**Files not uploading**
- Check file size limits
- Ensure file type is supported
- Try a different browser

**Calendar not showing events**
- Ensure tasks have due dates set
- Check that projects have start and end dates
- Refresh the calendar view

## Support

For additional help or questions:
- Contact your system administrator
- Check the technical documentation (README.md)
- Report bugs or issues through the proper channels

## Glossary

- **Project**: A planned undertaking with specific goals and timelines
- **Task**: A specific piece of work within a project
- **Milestone**: A significant point or event in a project
- **Resource**: A person or asset allocated to a project
- **Gantt Chart**: A visual timeline of project activities
- **Kanban Board**: A visual workflow management tool
- **Time Tracking**: Recording time spent on tasks
- **Client**: An external organization or individual using the system
- **User**: A person with access to the system
- **Role**: The permissions and access level of a user
