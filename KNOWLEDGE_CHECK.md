# Lab 0 – Knowledge Check

**1. Why is it useful to create a feature branch instead of making changes directly on `main`?**

To work on changes without affecting the main branch. It also allows us to test and review changes before merging them into main.

**2. What is the purpose of a `.gitignore` file?**

Tells Git which files to ignore and not track in the repository, so they are not included in commits.

**3. What is the difference between `git add` and `git commit`?**

`git add` stages changes to make them ready to be committed.

`git commit` saves the staged changes as a new commit in the local repository.

**4. What does `git push` do?**

Uploads local commits to a remote repository on GitHub, so the changes become available on the remote repository.

**5. What are the base and compare branches in a pull request?**

The base branch is the branch we want to merge our changes into.

The compare branch is the branch that contains the changes we want to contribute. It is compared with the base branch to show the changes that will be merged.

**6. Why might a pull request require reviews or status checks before it can be merged?**

To make sure the code is correct and does not have problems. Reviews and status checks help find mistakes before merging the changes into the main branch.

**7. After a pull request is merged on GitHub, why should you run `git pull` on your local `main` branch?**

To update the local main branch with the changes that were merged on GitHub and keep it synchronized with the remote repository.
