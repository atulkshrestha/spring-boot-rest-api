# Git Repository Setup and PR Creation Guide

## Step 1: Install Git (if not already installed)

Download and install Git from: https://git-scm.com/download/win

After installation, restart your terminal/command prompt.

## Step 2: Initialize Git Repository

Open PowerShell or Command Prompt in your project directory and run:

```powershell
cd C:\Users\Administrator\Documents\cursor-ai

# Initialize git repository
git init

# Configure git (if not already done)
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"
```

## Step 3: Create Initial Commit

```powershell
# Add all files
git add .

# Create initial commit
git commit -m "Initial commit: Spring Boot REST API with PR review workflows"
```

## Step 4: Create GitHub Repository

1. Go to https://github.com and sign in
2. Click the "+" icon in the top right → "New repository"
3. Repository name: `spring-boot-rest-api` (or your preferred name)
4. Description: "Spring Boot 3.3 REST API with automated PR reviews"
5. Choose **Public** or **Private**
6. **DO NOT** initialize with README, .gitignore, or license (we already have these)
7. Click "Create repository"

## Step 5: Connect Local Repository to GitHub

After creating the repository on GitHub, you'll see instructions. Run these commands:

```powershell
# Add remote repository (replace YOUR_USERNAME with your GitHub username)
git remote add origin https://github.com/YOUR_USERNAME/spring-boot-rest-api.git

# Rename default branch to main (if needed)
git branch -M main

# Push your code
git push -u origin main
```

## Step 6: Create a Feature Branch for PR

```powershell
# Create and switch to a new branch
git checkout -b feature/add-pr-review-workflows

# Or if you want to create a PR with current changes:
git checkout -b feature/initial-setup
```

## Step 7: Make Changes and Commit

If you have uncommitted changes:

```powershell
# Check status
git status

# Add specific files or all changes
git add .

# Commit changes
git commit -m "Add GitHub Actions PR review workflows"
```

## Step 8: Push Branch and Create PR

```powershell
# Push your branch to GitHub
git push -u origin feature/add-pr-review-workflows
```

After pushing, GitHub will show a banner with a link to create a PR, or:

1. Go to your repository on GitHub
2. Click "Compare & pull request" button (if shown)
3. Or click "Pull requests" tab → "New pull request"
4. Select your branch (`feature/add-pr-review-workflows`) to compare with `main`
5. Fill in the PR title and description
6. Click "Create pull request"

## Step 9: Watch the PR Review Workflow Run

Once you create the PR:
1. The GitHub Actions workflow will automatically trigger
2. You'll see a check running in the PR
3. The workflow will post review comments automatically
4. Review the comments and make any necessary changes

## Quick Reference Commands

```powershell
# Check status
git status

# View changes
git diff

# Add files
git add .

# Commit
git commit -m "Your commit message"

# Push to GitHub
git push

# Create new branch
git checkout -b branch-name

# Switch branches
git checkout branch-name

# View branches
git branch

# View commit history
git log --oneline
```

## Troubleshooting

### If git is not recognized:
- Make sure Git is installed and added to PATH
- Restart your terminal after installation
- Try using Git Bash instead of PowerShell

### If you need to update remote URL:
```powershell
git remote set-url origin https://github.com/YOUR_USERNAME/REPO_NAME.git
```

### If you want to start fresh:
```powershell
# Remove existing git repository
Remove-Item -Recurse -Force .git

# Start over
git init
git add .
git commit -m "Initial commit"
```

