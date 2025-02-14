1.	“When the app is started, the user is presented with the main menu, which allows the user to …”

a.	To start, my approach was to create a class called MainMenuUI that acts as the gateway to the app. In addition, the MainMenuUI will be responsible for triggering the entering of new/current job details, entering another job, adjusting comparisons, and comparing job offers. The editCurrentJob() will trigger JobHandler’s loadOrEditCurrentJob(). The enterJobOffer() will call JobHandler’s enterNewJob(). adjustComparisons() will trigger the calling of AdjustmentSettings. And compareJobOffers will call CompareJobOffer’s class to compare and communicate with the JobHandler.

2.	“When choosing to enter current job details, a user will…”

a.	For this section I opted not to depict the UI because the core of this requirement is the engaging with a class I called the JobHandler class. When the MainMenu calls Enter Current Job (ie editCurrentJob()), this will trigger a call for JobHandler’s loadOrEditCurrent() method. There, loadOrEditCurrent() method will check if the currentJob is null. If so, then it’ll create a new Job object to add to the jobList for later AND set to currentJob. If the currentJob isn’t null, then loadOrEditCurrent() will grab the currentJob.
After this, jobHandler will load up a GUI for the user to engage the Job object with. I did not depict the interface here because it’ll be handled by the UI, but in essence user can type in all the fields of the object (using Setters). Then the user can save() or cancel() the job which will return us to the main menu.


3.	“When choosing to enter job offers, a user will…”

a.	The process for this is very similar to point 2, but there are some minor differences. JobHandler will call addNewJob() instead. When done the JobHandler will call save() or cancel() depending on the user’s input. After doing either option, It can also call addNewJob() again, return to the MainMenu with cancel(), or call CompareJobOffer’s compareTwoJobs() to compare the current job with the new job they just added. If the current job detail isn’t available then the operation will just display a message to the user to add a current job.

4.	“When adjusting the comparison settings, the user can assign integer weights to…”

a.	The interface isn’t depicted here either because it’ll be handled entirely by the GUI. Because the weights of the comparisons are static throughout the app’s runtime (i.e. there aren’t any records kept of previous weights adjusted), it would be more apt for there to be a map (which will be static) where the name of the attribute is the key and the value is the integer or decimal value. If no weights were entered, the adjustment setting’s map will have already been initiated to have all weights set to 1.

5.	“When choosing to compare job offers, a user will…”

a.	The interface will also be handled by the GUI so the interface isn’t depicted in the diagram. However, before we discuss this specific requirement, we have to talk about the implementation of the job ranking algorithm (Requirement #6). 
The Job Score algorithm in jobRanking() in CompareJobOffers object will first call JobHandler’s weights map and use the fields (Yearly Salary, Yearly Bonus, Health insurance, etc) as keys to get the weights. Next, It’s time to grab JobHandler’s jobList to go through each job and grab the respectivc fields such as salary,, bonuses, and other integer values. When the weights are plugged into the equation, the values from the job and the weights are used to compute a score to be used as a float in the jobPriorityQueue, using the Job Score and the Job itself as a pair as an element in the queue.
The way the best to worst companies will be ranked will be by using the Job score and the Job itself in that same priority queue. Where the job score is used for priority and the Job object paired with it will be used to show in the ranked list to the user. 
As described briefly in bulletin 3, the CompareJobOffer’s compareTwoJobs() can be used here. The two jobs’ titles, companies, locations, etc will be displayed to the user as well as the Job Score to indicate which one was ranked better.

6.	“The user interface must be intuitive and responsive.”

a.	This will be handled entirely by the GUI implementation

7.	“For simplicity, you may assume there is a single system running the app (no communication or saving between devices is necessary).”

a.	This is already realized in the design diagram as evidenced by the lack of communication or saving between devices.

