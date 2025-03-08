package edu.gatech.seclass.jobcompare6300;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.lifecycle.ViewModelProvider;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class JobDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "job_database";
    private static final int DATABASE_VERSION = 1;

    // Table and column names
    private static final String TABLE_JOBS = "jobs";
    private static final String COLUMN_JOB_ID = "id";
    private static final String COLUMN_JOB_TITLE = "job_title";
    private static final String COLUMN_COMPANY = "company";
    private static final String COLUMN_CITY = "city";
    private static final String COLUMN_STATE = "state";
    private static final String COLUMN_COST_OF_LIVING_INDEX = "cost_of_living_index";
    private static final String COLUMN_SALARY = "salary";
    private static final String COLUMN_BONUS = "bonus";
    private static final String COLUMN_TUITION_REIMBURSEMENT = "tuition_reimbursement";
    private static final String COLUMN_HEALTH_INSURANCE = "health_insurance";
    private static final String COLUMN_EMPLOYEE_DISCOUNT = "employee_discount";
    private static final String COLUMN_ADOPTION_ASSISTANCE = "adoption_assistance";
    private static final String COLUMN_CURRENT_JOB = "current_job";

    private static final String COLUMN_WEIGHT_ID = "weight_id";
    private static final String TABLE_WEIGHTS = "weights";
    private static final String COLUMN_SALARY_WEIGHT = "salary_weight";
    private static final String COLUMN_BONUS_WEIGHT = "bonus_weight";
    private static final String COLUMN_TUITION_WEIGHT = "tuition_weight";
    private static final String COLUMN_HEALTH_WEIGHT = "health_weight";
    private static final String COLUMN_EMP_DISCOUNT_WEIGHT = "emp_discount_weight";
    private static final String COLUMN_ADOPTION_WEIGHT = "adoption_weight";

    private static JobDatabaseHelper instance;

    // SQL statement to create the jobs table
    private static final String CREATE_TABLE_JOBS =
            "CREATE TABLE " + TABLE_JOBS + "(" +
                    COLUMN_JOB_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                    COLUMN_JOB_TITLE + " TEXT," +
                    COLUMN_COMPANY + " TEXT," +
                    COLUMN_CITY + " TEXT," +
                    COLUMN_STATE + " TEXT," +
                    COLUMN_COST_OF_LIVING_INDEX + " INTEGER," +
                    COLUMN_SALARY + " REAL," +
                    COLUMN_BONUS + " REAL," +
                    COLUMN_TUITION_REIMBURSEMENT + " REAL," +
                    COLUMN_HEALTH_INSURANCE + " REAL," +
                    COLUMN_EMPLOYEE_DISCOUNT + " REAL," +
                    COLUMN_ADOPTION_ASSISTANCE + " REAL," +
                    COLUMN_CURRENT_JOB + " INTEGER" +
                    ")";

    // SQL statement to create the weights table
    private static final String CREATE_TABLE_WEIGHTS =
            "CREATE TABLE " + TABLE_WEIGHTS + "(" +
                    COLUMN_WEIGHT_ID + " TEXT PRIMARY KEY," +
                    COLUMN_SALARY_WEIGHT + " INTEGER," +
                    COLUMN_BONUS_WEIGHT + " INTEGER," +
                    COLUMN_TUITION_WEIGHT + " INTEGER," +
                    COLUMN_HEALTH_WEIGHT + " INTEGER," +
                    COLUMN_EMP_DISCOUNT_WEIGHT + " INTEGER," +
                    COLUMN_ADOPTION_WEIGHT + " INTEGER" +
                    ")";

    public JobDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_JOBS);
        db.execSQL(CREATE_TABLE_WEIGHTS);

        // insert default values for table_weights if empty
        Cursor cursor = db.query(TABLE_WEIGHTS, null, null, null, null, null, null);
        if (cursor.getCount() == 0) { // If no rows exist
            // Insert default weights row
            ContentValues defaultValues = new ContentValues();
            defaultValues.put(COLUMN_WEIGHT_ID, "1");
            defaultValues.put(COLUMN_SALARY_WEIGHT, 1);
            defaultValues.put(COLUMN_BONUS_WEIGHT, 1);
            defaultValues.put(COLUMN_TUITION_WEIGHT, 1);
            defaultValues.put(COLUMN_HEALTH_WEIGHT, 1);
            defaultValues.put(COLUMN_EMP_DISCOUNT_WEIGHT, 1);
            defaultValues.put(COLUMN_ADOPTION_WEIGHT, 1);

            db.insert(TABLE_WEIGHTS, null, defaultValues);
        }
        cursor.close();
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Handle database upgrades if needed
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_JOBS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_WEIGHTS);
        onCreate(db);
    }

    // Method to add a new job to the database
    public long addJob(Job job) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_JOB_TITLE, job.getJobTitle());
        values.put(COLUMN_COMPANY, job.getCompany());
        values.put(COLUMN_CITY, job.getCity());
        values.put(COLUMN_STATE, job.getState());
        values.put(COLUMN_COST_OF_LIVING_INDEX, job.getCostOfLivingIndex());
        values.put(COLUMN_SALARY, job.getSalary());
        values.put(COLUMN_BONUS, job.getBonus());
        values.put(COLUMN_TUITION_REIMBURSEMENT, job.getTuitionReimbursement());
        values.put(COLUMN_HEALTH_INSURANCE, job.getHealthInsurance());
        values.put(COLUMN_EMPLOYEE_DISCOUNT, job.getEmployeeDiscount());
        values.put(COLUMN_ADOPTION_ASSISTANCE, job.getAdoptionAssistance());
        values.put(COLUMN_CURRENT_JOB, job.getCurrentJob());

        // Insert the row and get the ID
        long id = db.insert(TABLE_JOBS, null, values);
        db.close();
        return id;
    }

    public long addWeights(JobScoreWeights weights) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_WEIGHT_ID, "1");
        values.put(COLUMN_SALARY_WEIGHT, weights.getSalaryWeight());
        values.put(COLUMN_BONUS_WEIGHT, weights.getBonusWeight());
        values.put(COLUMN_TUITION_WEIGHT, weights.getTuitionWeight());
        values.put(COLUMN_HEALTH_WEIGHT, weights.getHealthInsuranceWeight());
        values.put(COLUMN_EMP_DISCOUNT_WEIGHT, weights.getEmployeeDiscountWeight());
        values.put(COLUMN_ADOPTION_WEIGHT, weights.getAdoptionWeight());

        long id = db.update(TABLE_WEIGHTS, values, COLUMN_WEIGHT_ID + " = ?", new String[]{weights.getId()});
        db.close();
        return id;
    }

    public long updateJob(Job job) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_CURRENT_JOB, 1);
        values.put(COLUMN_JOB_TITLE, job.getJobTitle());
        values.put(COLUMN_COMPANY, job.getCompany());
        values.put(COLUMN_CITY, job.getCity());
        values.put(COLUMN_STATE, job.getState());
        values.put(COLUMN_COST_OF_LIVING_INDEX, job.getCostOfLivingIndex());
        values.put(COLUMN_SALARY, job.getSalary());
        values.put(COLUMN_BONUS, job.getBonus());
        values.put(COLUMN_TUITION_REIMBURSEMENT, job.getTuitionReimbursement());
        values.put(COLUMN_HEALTH_INSURANCE, job.getHealthInsurance());
        values.put(COLUMN_EMPLOYEE_DISCOUNT, job.getEmployeeDiscount());
        values.put(COLUMN_ADOPTION_ASSISTANCE, job.getAdoptionAssistance());
        values.put(COLUMN_CURRENT_JOB, job.getCurrentJob());

        long id = db.update(TABLE_JOBS, values, COLUMN_JOB_ID + " = ?", new String[]{String.valueOf(job.getId())});
        db.close();
        return id;
    }

    public JobScoreWeights getWeights() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        JobScoreWeights weights = new JobScoreWeights(); // Default values

        try {
            cursor = db.rawQuery("SELECT * FROM " + TABLE_WEIGHTS + " LIMIT 1", null);

            if (cursor != null && cursor.moveToFirst()) {
                weights.setId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_WEIGHT_ID)));
                weights.setSalaryWeight(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SALARY_WEIGHT)));
                weights.setBonusWeight(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_BONUS_WEIGHT)));
                weights.setTuitionWeight(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_TUITION_WEIGHT)));
                weights.setHealthInsuranceWeight(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_HEALTH_WEIGHT)));
                weights.setEmployeeDiscountWeight(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_EMP_DISCOUNT_WEIGHT)));
                weights.setAdoptionWeight(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ADOPTION_WEIGHT)));
            }
        } catch (Exception e) {
            // Log the exception or handle it accordingly
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        return weights;
    }

    public List<Job> getAllJobs() {
        List<Job> jobList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_JOBS;

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Job job = new Job();

                int jobId = cursor.getColumnIndex(COLUMN_JOB_ID);
                int jobTitleIndex = cursor.getColumnIndex(COLUMN_JOB_TITLE);
                int companyIndex = cursor.getColumnIndex(COLUMN_COMPANY);
                int cityIndex = cursor.getColumnIndex(COLUMN_CITY);
                int stateIndex = cursor.getColumnIndex(COLUMN_STATE);
                int costOfLivingIndex = cursor.getColumnIndex(COLUMN_COST_OF_LIVING_INDEX);
                int salaryIndex = cursor.getColumnIndex(COLUMN_SALARY);
                int bonusIndex = cursor.getColumnIndex(COLUMN_BONUS);
                int tuitionIndex = cursor.getColumnIndex(COLUMN_TUITION_REIMBURSEMENT);
                int healthInsuranceIndex = cursor.getColumnIndex(COLUMN_HEALTH_INSURANCE);
                int empDiscountIndex = cursor.getColumnIndex(COLUMN_EMPLOYEE_DISCOUNT);
                int adoptionIndex = cursor.getColumnIndex(COLUMN_ADOPTION_ASSISTANCE);
                int currentJobIndex = cursor.getColumnIndex(COLUMN_CURRENT_JOB);

                if (jobId != -1) {
                    job.setId(cursor.getString(jobId));
                }
                if (jobTitleIndex != -1) {
                    job.setJobTitle(cursor.getString(jobTitleIndex));
                }
                if (companyIndex != -1) {
                    job.setCompany(cursor.getString(companyIndex));
                }
                if (cityIndex != -1) {
                    job.setCity(cursor.getString(cityIndex));
                }
                if (stateIndex != -1) {
                    job.setState(cursor.getString(stateIndex));
                }
                if (costOfLivingIndex != -1) {
                    job.setCostOfLivingIndex(cursor.getInt(costOfLivingIndex));
                }
                if (salaryIndex != -1) {
                    job.setSalary(cursor.getFloat(salaryIndex));
                }
                if (bonusIndex != -1) {
                    job.setBonus(cursor.getFloat(bonusIndex));
                }
                if (tuitionIndex != -1) {
                    job.setTuitionReimbursement(cursor.getFloat(tuitionIndex));
                }
                if (healthInsuranceIndex != -1) {
                    job.setHealthInsurance(cursor.getFloat(healthInsuranceIndex));
                }
                if (empDiscountIndex != -1) {
                    job.setEmployeeDiscount(cursor.getFloat(empDiscountIndex));
                }
                if (adoptionIndex != -1) {
                    job.setAdoptionAssistance(cursor.getFloat(adoptionIndex));
                }
                if (currentJobIndex != -1) {
                    job.setCurrentJob(cursor.getInt(currentJobIndex));
                }

                jobList.add(job);

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return jobList;
    }

}