# GitHub setup

The proposed private repository is `28CodeSid/lsus-campus-map`. Invite `prashantbaniya2` under **Settings → Collaborators → Add people**. For an assistant-managed upload, create the repository with a README and share the repository URL with the assistant.

## Publish from the Git bundle yourself

Create the private repository **without initializing files** if you plan to push the exact existing Git history from the terminal. The downloaded ZIP contains `history.bundle`. In a Bash or Git Bash terminal, open the extracted package folder and run:

```bash
git clone history.bundle lsus-campus-map
cd lsus-campus-map
git remote set-url origin https://github.com/28CodeSid/lsus-campus-map.git
git push -u origin main
```

If your repository already has an initial README commit, fetch it and merge `origin/main` with `--allow-unrelated-histories` locally before pushing. Keep the project’s README when resolving any conflict.

## Collaborate

Once your teammate accepts the invitation, each of you can clone the repo, create a branch, commit your own pattern work and extension, and open a pull request. Keep your actual PR links in [contributions.md](contributions.md). Run the checks before merging, then verify the UML and slides still describe the code. Follow your instructor’s access instructions before submitting a private repository link.
