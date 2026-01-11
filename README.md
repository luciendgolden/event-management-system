# Git Collaboration Tutorial
This tutorial will guide you through the process of collaborating on our GitLab project to ensure an organized and linear history on our master branch.

E.g. This approach simplifies the project's history and makes it easier to understand. Here's an example of what it might look like:

```
A---B---C---F---G---H (master)
     \       \
      D--E--F (feature-1)
           \
            I--J (feature-2)
```

In this example:

* A, B, and C are the initial commits in the master branch.
* A new branch feature-1 is created from commit B for developing a new feature. Commits D, E, and F represent the work done on this feature.
* Once feature-1 is complete, the commits D, E, and F are squashed into a single commit G and merged into the master branch.
* Similarly, a new branch feature-2 is created from commit E for developing another feature. Commits I and J represent the work done on this feature.
* Once feature-2 is complete, the commits I and J are squashed into a single commit H and merged into the master branch.

## Step 1: Create or Relate to an Issue
Before starting your work, create a new issue or select an existing one to work on. Issues help us to track our tasks and ensure that everyone is aware of the work being done.

To create a new issue, navigate to the GitLab project page, click on "Issues," then "New issue." Fill in the title, description, and assign it to yourself or a team member. Click "Submit issue" to create the issue.

If you're working on an existing issue, make a note of the issue number (e.g., #123).

## Step 3: Create a New Branch
Create a new branch from the latest version of the master branch:

```
git checkout master
git pull
git checkout -b <your_branch_name>
```

Replace `<your_branch_name>` with a descriptive name for your branch, such as `feature/user-registration` or `bugfix/login-issue` or alternatively click into the issue and select "Create merge request and branch" and check it out locally. The branch will be created as source branch "IssueNr-IssueTitle" from the target branch (usually master). From there all of your changes will be pushed and seen directly in the automatically created Merge Request.

## Step 4: Make Changes and Commit
Make the necessary changes to the code or files in your local repository. Once you have made your changes, stage them:

```
git add <file>
```

Or stage all changes:

```
git add .
```

Now, commit the staged changes with a meaningful commit message that references the issue you're working on:

```
git commit -m "Your commit message (Closes #123)"
```

Replace #123 with the issue number you noted earlier.

## Step 5: Push Your Branch to GitLab
Push your local branch to GitLab:

```
git push -u origin <your_branch_name>
```

Replace `<your_branch_name>` with the name of the branch you created earlier.

## Step 6: Create a Draft Merge Request
After pushing your branch, navigate to your project page on GitLab. GitLab will display a notification that a new branch has been pushed. Click on "Create Merge Request."

Fill in the necessary details for your merge request, such as title, description, and assignee. To create the merge request as a draft, add "Draft:" at the beginning of the title (e.g., "Draft: Implement user registration"). This indicates that the merge request is still under maintenance and not ready for review in order to be merged onto master branch.

Reference the issue in the description:

```
See #IssueNr

Closes #IssueNr
```

Click on "Submit Merge Request" to create the draft merge request if applicable.

## Step 7: Review, Discuss, and Approve
When your work on the branch once it is complete and there are no merge conflicts, remove "Draft:" from the merge request title or click the "Mark as ready" button. This will notify your team members that your merge request is ready for review.

Collaborators can now review your changes, leave comments, and discuss any modifications required. You can make additional commits to your branch and push them to GitLab. The new commits will automatically be added to the merge request.

Once the changes are approved, you or the reviewer can merge the branch into the master branch.

Following these steps, we can efficiently collaborate on our GitLab project using the draft merge request workflow. Remember to always communicate with your team, create descriptive commit messages, reference issues in your commits, and address feedback to ensure a smooth collaboration process.

## Step 8: Resolve Conflicts (if needed)
If there are conflicts between your branch and the master branch, you'll need to resolve them before the merge request can be accepted. To do this:

1. Update your local master branch:

```
git checkout master
git pull
```

2. Switch back to your feature branch and merge the updated master branch into it:

```
git checkout <your_branch_name>
git merge master
```

3. Resolve the conflicts manually by editing the affected files, then stage and commit the resolved files:

```
git add <resolved_file>
git commit -m "Resolve merge conflicts"
```

4. Push the changes to GitLab:

```
git push
```

Now the merge request should be conflict-free and ready to be merged.

## Step 9: Cleanup and Keep Your Local Repository Up-to-date
After your merge request is merged, it's a good practice to delete your local feature branch and update your local master branch:

1. Switch to the master branch:

```
git checkout master
```

2. Pull the latest changes:

```
git pull
```

Delete your local feature branch:

```
git branch -d <your_branch_name>
```

Please make sure that your branch has also been deleted on our repository, so we can prevent having tons of unused branches which have already been merged into master.

By following this tutorial, we can effectively collaborate on our GitLab project while adhering to best practices for creating and relating to issues, working with branches, and using draft merge requests.


# What is GIT used for?

In this course, unless otherwise explicitly stated, your exercises will be submitted via GitLab. The last commit pushed before the deadline to the master branch on GitLab is decisive for the evaluation, grading, and feedback. The feedback will be provided here, i.e., on GitLab in a **DESIGN or FINAL milestone** respectively. To access these milestones check out the toolbar entry on the left named “Tickets” in German or “Issues” in English. The (preliminary) achieved points will be published using Moodle. 

**Do not change the name of the master branch**: it must be called master. Only data that is in the master branch before the deadline (therefore committed and pushed before the deadline) will be taken into account during the submission interviews and evaluation. Double check that you use the correct repository (i.e., the one relevant for this semester and this course). 

# How do I get local access to this repository?

To work optimally with this repository, you should mirror it to your local workstation. To do this, use the `git clone <yourRepoUrl>` command. To get hold of the required repository URL scroll up till you see a blue button labeled Clone - click it. Select the URL provided by “Clone with HTTPS”. This should be similar to https://git01lab.cs.univie.ac.at/......

An alternative would be “Clone with SSH”. We typically only recommend it if you have already a bit of experience with Git and SSH. For example, because this would require you to create public and private keys for authentication reasons.  

**Problems with the certificates**: If you are experiencing problems cloning your Git repository and you are experiencing problems with certificate validation, a quick solution is to turn it off (as a last resort). You can use the following command: git config --global http.sslVerify false

# How do I use this repository?

Clone this repository as indicated above. Then you can interact with it based on standard git commands, such as, `git add`, `commit`, `push`, `checkout` etc. To do so you will need to specify your name and email address after the initial clone. This information is subsequently automatically used during each commit. Use the following commands to do so:

> `git config --global user.name "My name"`

> `git config --global user.email a123456@univie.ac.at`

Use your **real name** (i.e., not a nickname or an abbreviation) and your official **university mail address** (mandatory). Further, we recommend that you and your team members organize their efforts (e.g., work packages and their assignment) but also critical communication (e.g., if team members are unresponsive) here in GitLab using Git issues.

# How are questions handled?

For general inquiries (which are relevant for multiple teams) please use the [Moodle Disscussion Forum - Practical Assignment](https://moodle.univie.ac.at/mod/forum/view.php?id=16414102). In case of individual inquiries, please contact our **tutors first** either via ase.tutor@swa.univie.ac.at or GitLab handle
- Robert Sama (git handle @roberts95) 
- Samuel Mitterrutzner (git handle @samuelm00) 

If they is unable to provide assistance, they will forward your inquiry to the relevant supervisor. 

For exceptional situations, e.g., team building issues, you can also contact your supervisor directly. Based on experience, most Git issues are not related to us but are focused on internal team communications. Hence, if you want to contact a tutor or supervisor, always use their Git handles in your issues such that the respective person is notified about your inquiry by GitLab.

Your **team supervisor** can be identified based on your team’s id. 
- For teams `010X` the supervisor is Pierre-Jean Quéval (git handle @quevalp84). 
- For teams `020X` the supervisor is Nicole Lueger (git handle @luegern93). 
- For teams `030X` the supervisor is Amirali Amiri (git handle @amiralia57).
- For teams `040X` the supervisor is Amine El Malki (git handle @elmalkia29).
- For teams `050X` the supervisor is Stephen Warnett (git handle @stephenw64).
- For teams `060X` the supervisor is Maximilian Wöhrer (git handle @woehrea2).

Use these git handles to specifically address a person in a Git issue. Please **do not use** @all as this would notify all supervisors, use the specific handle of your supervisor listed above. As a last resort, you can contact the course [email](mailto:ase@swa.univie.ac.at). 

# Which functions should not be used?

GitLab is a powerful software that allows you to customize numerous settings and choose from various features. We would advise you to treat these settings and features with **respect and care**. For example, by simply clicking on each button, ignoring warnings etc. one could delete this repositorie’s master branch for good (no we can’t restore it eather). So: Think before you click!

