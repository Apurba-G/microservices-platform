# Automated GitHub Upload & Commit Script
Write-Host "====================================================" -ForegroundColor Cyan
Write-Host " Preparing GitHub Repository Push" -ForegroundColor Cyan
Write-Host "====================================================" -ForegroundColor Cyan

# 1. Clean Nested .git Folders if present
Remove-Item -Recurse -Force config-server\.git, service-registry\.git, api-gateway\.git, auth-service\.git, employee-service\.git -ErrorAction SilentlyContinue

# 2. Stage All Files
Write-Host "Staging files for commit..." -ForegroundColor Yellow
git add .

# 3. Prompt or Use Default Commit Message
$commitMessage = $args[0]
if ([string]::IsNullOrWhiteSpace($commitMessage)) {
    $commitMessage = "feat: Add complete unit tests, automation scripts and microservices infrastructure"
}

Write-Host "Committing with message: '$commitMessage'" -ForegroundColor Yellow
git commit -m "$commitMessage"

# 4. Push to Remote Branch
Write-Host "Pushing to GitHub remote repository..." -ForegroundColor Yellow
git push -u origin main

if ($LASTEXITCODE -eq 0) {
    Write-Host "====================================================" -ForegroundColor Cyan
    Write-Host "🚀 GITHUB PUSH COMPLETED SUCCESSFULLY!" -ForegroundColor Green
    Write-Host "====================================================" -ForegroundColor Cyan
} else {
    Write-Host "❌ Git Push Encountered an Issue. Try running git push --force if repository was reset." -ForegroundColor Red
}
