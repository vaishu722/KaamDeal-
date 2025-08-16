package com.runtime.dao;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.runtime.model.Application;
import com.runtime.model.Job;
import com.runtime.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional; // Added for better handling of single item retrieval

// Import Firebase Admin SDK classes (you'll uncomment these when setting up Firestore)
// import com.google.firebase.FirebaseApp;
// import com.google.firebase.FirebaseOptions;
// import com.google.auth.oauth2.GoogleCredentials;
// import com.google.firebase.cloud.FirestoreClient;
// import com.google.cloud.firestore.Firestore;
// import com.google.cloud.firestore.DocumentReference;
// import com.google.cloud.firestore.CollectionReference;
// import com.google.api.core.ApiFuture;
// import com.google.cloud.firestore.QueryDocumentSnapshot;
// import com.google.cloud.firestore.QuerySnapshot;
// import com.google.cloud.firestore.WriteResult;
// import com.google.cloud.firestore.DocumentSnapshot;
// import java.io.FileInputStream;

import com.runtime.model.Notification;

public class DataStore {
    private static DataStore instance;

    // In-memory lists (will be replaced by Firestore operations)
    private List<Job> jobs;
    private List<Application> applications;
    private List<User> users; // For storing user profiles beyond Firebase Auth
    private List<Notification> notifications; // Added notifications list

    // Firestore instance (will be initialized when setting up Firestore)
    private Firestore db;

    private DataStore() {
        jobs = new ArrayList<>();
        applications = new ArrayList<>();
        users = new ArrayList<>();
        notifications = new ArrayList<>();
        // Initialize Firebase here (you'll uncomment and complete this later)
        // try {
        //     FileInputStream serviceAccount = new FileInputStream("path/to/your/serviceAccountKey.json"); // IMPORTANT: Replace with your actual path
        //     FirebaseOptions options = new FirebaseOptions.Builder()
        //         .setCredentials(GoogleCredentials.fromStream(serviceAccount))
        //         .build();
        //     FirebaseApp.initializeApp(options);
        //     db = FirestoreClient.getFirestore();
        //     System.out.println("Firebase initialized.");
        // } catch (Exception e) {
        //     System.err.println("Error initializing Firebase: " + e.getMessage());
        //     e.printStackTrace();
        // }
    }

    public static synchronized DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    // --- Job Operations ---
    public void addJob(Job job) {
        // In-memory (for now):
        // Assign a simple in-memory ID if not using Firebase ID yet
        if (job.getJobId() == null || job.getJobId().isEmpty()) {
            job.setJobId("job_" + (jobs.size() + 1));
        }
        jobs.add(job);
        System.out.println("Job added to in-memory store: " + job.getDescription());

        // For Firebase (uncomment and implement later):
        // DocumentReference docRef = db.collection("jobs").document();
        // job.setJobId(docRef.getId()); // Set Firestore-generated ID
        // ApiFuture<WriteResult> result = docRef.set(job);
        // try {
        //     System.out.println("Job saved to Firestore with ID: " + result.get().getUpdateTime());
        // } catch (Exception e) {
        //     System.err.println("Error adding job to Firestore: " + e.getMessage());
        // }
    }

    public List<Job> getAllJobs() {
        // In-memory (for now):
        return new ArrayList<>(jobs); // Return a copy to prevent external modification

        // For Firebase (uncomment and implement later):
        // List<Job> firestoreJobs = new ArrayList<>();
        // ApiFuture<QuerySnapshot> future = db.collection("jobs").get();
        // try {
        //     List<QueryDocumentSnapshot> documents = future.get().getDocuments();
        //     for (QueryDocumentSnapshot document : documents) {
        //         firestoreJobs.add(document.toObject(Job.class));
        //     }
        // } catch (Exception e) {
        //     System.err.println("Error getting jobs from Firestore: " + e.getMessage());
        // }
        // return firestoreJobs;
    }

    public Optional<Job> getJobById(String jobId) {
        // In-memory (for now):
        return jobs.stream().filter(j -> j.getJobId() != null && j.getJobId().equals(jobId)).findFirst();

        // For Firebase (uncomment and implement later):
        // DocumentReference docRef = db.collection("jobs").document(jobId);
        // ApiFuture<DocumentSnapshot> future = docRef.get();
        // try {
        //     DocumentSnapshot document = future.get();
        //     if (document.exists()) {
        //         return Optional.of(document.toObject(Job.class));
        //     }
        // } catch (Exception e) {
        //     System.err.println("Error getting job from Firestore: " + e.getMessage());
        // }
        // return Optional.empty();
    }

    // --- Application Operations ---
    public void addApplication(Application application) {
        // In-memory (for now):
        // Assign a simple in-memory ID if not using Firebase ID yet
        if (application.getApplicationId() == null || application.getApplicationId().isEmpty()) {
            application.setApplicationId("app_" + (applications.size() + 1));
        }
        applications.add(application);
        System.out.println("Application added to in-memory store: " + application.getKamgarName());

        // For Firebase (uncomment and implement later):
        // DocumentReference docRef = db.collection("applications").document();
        // application.setApplicationId(docRef.getId()); // Set Firestore-generated ID
        // ApiFuture<WriteResult> result = docRef.set(application);
        // try {
        //     System.out.println("Application saved to Firestore with ID: " + result.get().getUpdateTime());
        // } catch (Exception e) {
        //     System.err.println("Error adding application to Firestore: " + e.getMessage());
        // }
    }

    public List<Application> getAllApplications() {
        // In-memory (for now):
        return new ArrayList<>(applications);

        // For Firebase (uncomment and implement later):
        // List<Application> firestoreApplications = new ArrayList<>();
        // ApiFuture<QuerySnapshot> future = db.collection("applications").get();
        // try {
        //     List<QueryDocumentSnapshot> documents = future.get().getDocuments();
        //     for (QueryDocumentSnapshot document : documents) {
        //         firestoreApplications.add(document.toObject(Application.class));
        //     }
        // } catch (Exception e) {
        //     System.err.println("Error getting applications from Firestore: " + e.getMessage());
        // }
        // return firestoreApplications;
    }

    public List<Application> getApplicationsByOwnerEmail(String ownerEmail) {
        List<Application> filtered = new ArrayList<>();
        for (Application app : applications) {
            if (app.getJobId() != null) {
                // Find the Job object for this application
                Optional<Job> jobOpt = jobs.stream()
                        .filter(j -> j.getJobId() != null && j.getJobId().equals(app.getJobId()))
                        .findFirst();
                if (jobOpt.isPresent() && jobOpt.get().getPostedBy() != null
                        && jobOpt.get().getPostedBy() != null
                        && ((String) jobOpt.get().getPostedBy()).equalsIgnoreCase(ownerEmail)) {
                    filtered.add(app);
                }
            }
        }
        return filtered;
    }

    public List<Application> getApplicationsByWorkerEmail(String workerEmail) {
        List<Application> filtered = new ArrayList<>();
        for (Application app : applications) {
            if (app.getKamgarId() != null && app.getKamgarId().equalsIgnoreCase(workerEmail)) {
                filtered.add(app);
            }
        }
        return filtered;
    }

    public void updateApplicationStatus(String applicationId, String newStatus) {
        // In-memory (for now):
        applications.stream()
            .filter(app -> app.getApplicationId() != null && app.getApplicationId().equals(applicationId))
            .findFirst()
            .ifPresent(app -> app.setStatus(newStatus));
        System.out.println("Application status updated for ID: " + applicationId + " to " + newStatus);

        // For Firebase (uncomment and implement later):
        // DocumentReference docRef = db.collection("applications").document(applicationId);
        // ApiFuture<WriteResult> future = docRef.update("status", newStatus);
        // try {
        //     System.out.println("Application status updated in Firestore: " + future.get().getUpdateTime());
        // } catch (Exception e) {
        //     System.err.println("Error updating application status in Firestore: " + e.getMessage());
        // }
    }

    // --- User Profile Operations ---
    public void addUserProfile(User user) {
        // In-memory (for now):
        users.add(user);
        System.out.println("User profile added to in-memory store: " + user.getEmail());
    }

    // Firestore instance (will be initialized when setting up Firestore)
    // private Firestore db;

    public void addNotification(Notification notification) {
        if (notification.getUserId() == null) {
            System.err.println("Warning: Attempted to add notification with null userId");
            return;
        }
        notifications.add(notification);
        System.out.println("Notification added to in-memory list for user: " + notification.getUserId());

        if (db != null) {
            try {
                ApiFuture<DocumentReference> future = db.collection("notifications").add(notification);
                future.get();
                System.out.println("Notification saved to Firestore for user: " + notification.getUserId());
            } catch (Exception e) {
                System.err.println("Error saving notification to Firestore: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    public List<Notification> getNotificationsForUser(String userId) {
        List<Notification> userNotifications = new ArrayList<>();
        if (db != null) {
            try {
                ApiFuture<QuerySnapshot> future = db.collection("notifications")
                        .whereEqualTo("userId", userId)
                        .get();
                List<QueryDocumentSnapshot> documents = future.get().getDocuments();
                for (QueryDocumentSnapshot doc : documents) {
                    Notification notification = doc.toObject(Notification.class);
                    userNotifications.add(notification);
                }
                System.out.println("Fetched " + userNotifications.size() + " notifications from Firestore for user: " + userId);
            } catch (Exception e) {
                System.err.println("Error fetching notifications from Firestore: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            if (notifications != null) {
                for (Notification n : notifications) {
                    if (n.getUserId() != null && n.getUserId().equals(userId)) {
                        userNotifications.add(n);
                    }
                }
            }
        }
        return userNotifications;
    }

    public void updateUserProfile(User user) {
        // In-memory (for now):
        users.stream()
            .filter(u -> u.getUid().equals(user.getUid()))
            .findFirst()
            .ifPresent(existingUser -> {
                existingUser.setName(user.getName());
                existingUser.setEmail(user.getEmail());
                existingUser.setRole(user.getRole());
            });
        System.out.println("User profile updated in-memory for UID: " + user.getUid());

        // For Firebase (uncomment and implement later):
        // DocumentReference docRef = db.collection("users").document(user.getUid());
        // ApiFuture<WriteResult> future = docRef.set(user); // Overwrites the document
        // try {
        //     System.out.println("User profile updated in Firestore: " + future.get().getUpdateTime());
        // } catch (Exception e) {
        //     System.err.println("Error updating user profile in Firestore: " + e.getMessage());
        // }
    }

    public User getUserByName(String name) {
        // In-memory implementation to find user by name
        return users.stream()
            .filter(u -> u.getName() != null && u.getName().equals(name))
            .findFirst()
            .orElse(null);
    }

    public User getUserByEmail(String email) {
        // In-memory implementation to find user by email
        return users.stream()
            .filter(u -> u.getEmail() != null && u.getEmail().equalsIgnoreCase(email))
            .findFirst()
            .orElse(null);
    }

    public void addUser(User newUser) {
        // In-memory implementation to add a new user
        users.add(newUser);
        System.out.println("User added to in-memory store: " + newUser.getName());
    }

    public Job[] getJobs() {
        // In-memory implementation to return all jobs as array
        return jobs.toArray(new Job[0]);
    }

    public List<Application> getApplications() {
        // In-memory implementation to return all applications
        return new ArrayList<>(applications);
    }

    // You might also need methods to filter jobs by malakId, applications by kamgarId, etc.
    // These will be implemented when integrating with Firestore queries.
}
