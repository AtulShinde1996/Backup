### 1️⃣ What is Jenkins?



#### Definition:

Jenkins is an open-source automation server used to automate parts

of software development, like building, testing, and deploying code.



Key Points:



Written in Java



Runs on Windows, Linux, Mac, or Docker



Has a web-based interface



Extensible with hundreds of plugins



Use Case:

Imagine a team of developers pushing code to GitHub.

 Jenkins automatically builds the project, runs tests, and deploys the application—without manual intervention.





======================================================================================================================



### Jenkins Architecture:-



Jenkins Master (Controller)



Jenkins Agents (Workers/Nodes)



Build Jobs / Pipelines



Plugins

---------------------------------

###### 1️⃣ Jenkins Master (Controller)



**Role**: The master is the brain of Jenkins. It controls the entire system.



**Responsibilities**:



Hosts the Jenkins UI (dashboard for jobs, pipelines, and configurations)



Schedules jobs and assigns builds to agents



Manages configurations and plugins



Tracks build history, logs, and results



-----------------------------------------------

###### 2️⃣ Jenkins Agents (Workers/Nodes)



**Role**: Agents are machines that perform the actual work (builds, tests, deployments).



**Responsibilities**:



Run jobs assigned by the master



Can run multiple builds in parallel



-------------------------------------------------------

###### 3️⃣ Build Jobs / Pipelines



**Jobs are instructions for Jenkins: what to build, test, and deploy.**



Types of jobs:



**Freestyle Projects**: Simple build steps, easy for beginners



**Pipeline Projects**: Defined in code (Jenkinsfile), supports stages, parallel builds, and complex workflows



-------------------------------------------------------

###### 4️⃣ Plugins



Plugins is nothing but featcher of Jenkins.



























