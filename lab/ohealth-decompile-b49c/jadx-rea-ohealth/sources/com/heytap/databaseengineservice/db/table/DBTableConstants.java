package com.heytap.databaseengineservice.db.table;

/* loaded from: classes8.dex */
public class DBTableConstants {

    public static class AtrialFibril {
        public static final String ATRIAL_FIBRIL_STATUS = "atrial_fibril_status";
        public static final String CLIENT_DATA_ID = "client_data_id";
        public static final String DATA_CREATED_TIMESTAMP = "data_created_timestamp";
        public static final String DETAIL_TABLE_NAME = "DBAtrialFibrilDetail";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String DISPLAY = "display";
        public static final String METADATA = "metadata";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String RELIABILITY = "reliability";
        public static final String SSOID = "ssoid";
        public static final String SYNC_STATUS = "sync_status";
        public static final String UPDATED = "updated";
        public static final String WARN_FLAG = "warn_flag";
        public static final String WARN_TABLE_NAME = "DBAtrialFibrilWarn";
    }

    public static class BloodPressure {
        public static final String ARRHYTHMIA_FLG = "arrhythmia_flg";
        public static final String AVG_DIASTOLIC = "avg_diastolic";
        public static final String AVG_SYSTOLIC = "avg_systolic";
        public static final String BM_FLG = "bm_flg";
        public static final String BP_TYPE = "bp_type";
        public static final String COLLECT_EXCEPTION_TYPE = "collect_exception_type";
        public static final String CWS_FLG = "cws_flg";
        public static final String DATE = "date";
        public static final String DELETED = "deleted";
        public static final String DETAIL_TABLE_NAME = "DBBloodPressure";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String DIASTOLIC = "diastolic";
        public static final String DISPLAY = "display";
        public static final String EVALUATION = "evaluation";
        public static final String HIGH_NORMAL_TIMES = "high_normal_times";
        public static final String HIGH_TIMES = "high_times";
        public static final String LOW_TIMES = "low_times";
        public static final String MANUFACTURER = "manufacturer";
        public static final String MAX_DIASTOLIC = "max_diastolic";
        public static final String MAX_SYSTOLIC = "max_systolic";
        public static final String MEASURE_TIMESTAMP = "measure_timestamp";
        public static final String MILD_HYPERTENSION_TIMES = "mild_hypertension_times";
        public static final String MIN_DIASTOLIC = "min_diastolic";
        public static final String MIN_SYSTOLIC = "min_systolic";
        public static final String MODEL = "model";
        public static final String MODERATE_HYPERTENSION_TIMES = "moderate_hypertension_times";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String NORMAL_TIMES = "normal_times";
        public static final String PULSE = "pulse";
        public static final String SEVERE_HYPERTENSION_TIMES = "severe_hypertension_times";
        public static final String SSOID = "ssoid";
        public static final String STAT_TABLE_NAME = "DBBloodPressureStat";
        public static final String SYNC_STATUS = "sync_status";
        public static final String SYSTOLIC = "systolic";
        public static final String UPDATED = "updated";
    }

    public static class BreathRateTable {
        public static final String CONFIG = "config";
        public static final String DATA_CREATED_TIMESTAMP = "data_created_timestamp";
        public static final String DEVICE_TYPE = "device_type";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String DISPLAY = "display";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String SSOID = "ssoid";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBBreathRate";
        public static final String UPDATED = "updated";
        public static final String VALUE = "value";
    }

    public static class DBBloodOxygenSaturationDataStatTable {
        public static final String AVERAGE_BLOOD_OXYGEN_SATURATION = "average_blood_oxygen_saturation";
        public static final String BLOOD_OXYGEN_SATURATION_DROP = "blood_oxygen_saturation_drop";
        public static final String CLIENT_DATA_ID = "client_data_id";
        public static final String DATE = "date";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String ID = "_id";
        public static final String LOW_BLOOD_OXYGEN_SATURATION_DAY = "low_blood_oxygen_saturation_day";
        public static final String LOW_BLOOD_OXYGEN_SATURATION_TOTAL_TIME = "low_blood_oxygen_saturation_total_time";
        public static final String MAX_BLOOD_OXYGEN_SATURATION = "max_blood_oxygen_saturation";
        public static final String METADATA = "metadata";
        public static final String MIN_BLOOD_OXYGEN_SATURATION = "min_blood_oxygen_saturation";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String SSOID = "ssoid";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBBloodOxygenSaturationDataStat";
        public static final String TIMEZONE = "timezone";
        public static final String UPDATED = "updated";
    }

    public static class DBBloodOxygenSaturationTable {
        public static final String BLOOD_OXYGEN_SATURATION_TYPE = "blood_oxygen_saturation_type";
        public static final String BLOOD_OXYGEN_SATURATION_VALUE = "blood_oxygen_saturation_value";
        public static final String CLIENT_DATA_ID = "client_data_id";
        public static final String DATA_CREATED_TIMESTAMP = "data_created_timestamp";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String DISPLAY = "display";
        public static final String ID = "_id";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String SSOID = "ssoid";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBBloodOxygenSaturation";
        public static final String UPDATED = "updated";
    }

    public static class DBFamilyMemberInfoTable {
        public static final String AVATAR = "avatar";
        public static final String BIRTHDAY = "birthday";
        public static final String CREATED_TIMESTAMP = "created_timestamp";
        public static final String DELETED = "deleted";
        public static final String HEIGHT = "height";
        public static final String LAST_WEIGHT = "last_weight";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String SEX = "sex";
        public static final String SSOID = "ssoid";
        public static final String SUB_ACCOUNT = "sub_account";
        public static final String TABLE_NAME = "DBFamilyMemberInfoTable";
        public static final String USER_NAME = "user_name";
        public static final String USER_TAG_ID = "user_tag_id";
    }

    public static class DBFitCourseTable {
        public static final String COURSE_DETAIL = "course_detail";
        public static final String COURSE_ID = "course_id";
        public static final String COURSE_NAME = "course_name";
        public static final String DIFFICULTY_LEVEL = "difficulty_level";
        public static final String FINISH_NUMBER = "finish_number";
        public static final String ID = "_id";
        public static final String IMAGE_URL_RECORD = "image_url_record";
        public static final String IMAGE_URL_SHARE = "image_url_share";
        public static final String IMAGE_URL_THUMB = "image_url_thumb";
        public static final String JOIN_TIME = "join_time";
        public static final String LAST_TRAIN_TIME = "last_train_time";
        public static final String MODIFIED_TIME = "modified_time";
        public static final String NUMBER = "number";
        public static final String SSOID = "ssoid";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBFitCourse";
        public static final String THEORY_CALORIE = "theory_calorie";
        public static final String THEORY_DURATION = "theory_duration";
        public static final String TOTAL_CALORIE = "total_calorie";
        public static final String TOTAL_DURATION = "total_duration";
        public static final String TRAIN_TYPE = "train_type";
        public static final String TYPE = "type";
    }

    public static class DBFitPlanTable {
        public static final String DIFFICULTY_LEVEL = "difficulty_level";
        public static final String FINISHED_COURSE = "finished_course";
        public static final String ID = "_id";
        public static final String IMAGE_URL_DETAIL = "image_url_detail";
        public static final String IMAGE_URL_JOINED = "image_url_joined";
        public static final String IMAGE_URL_LIST = "image_url_list";
        public static final String JOIN_TIME = "join_time";
        public static final String LAST_TRAIN_TIME = "last_train_time";
        public static final String MODIFIED_TIME = "modified_time";
        public static final String NUMBER = "number";
        public static final String PLAN_DETAIL = "plan_detail";
        public static final String PLAN_ID = "plan_id";
        public static final String PLAN_NAME = "plan_name";
        public static final String SSOID = "ssoid";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBFitPlan";
        public static final String THEORY_CALORIE = "theory_calorie";
        public static final String THEORY_DURATION = "theory_duration";
        public static final String TOTAL_CALORIE = "total_calorie";
        public static final String TOTAL_DURATION = "total_duration";
        public static final String TRAIN_TYPE = "train_type";
        public static final String UPDATE_TIME = "update_time";
    }

    public static class DBHealthOriginDataTable {
        public static final String CLIENT_DATA_ID = "client_data_id";
        public static final String DATA = "data";
        public static final String DATA_TYPE = "data_type";
        public static final String DEL = "del";
        public static final String DEVICE_CATEGORY = "device_category";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String END_TIME = "end_time";
        public static final String ID = "_id";
        public static final String METADATA = "metadata";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String SSOID = "ssoid";
        public static final String START_TIME = "start_time";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBHealthOriginData";
        public static final String VERSION = "version";
    }

    public static class DBHearingHealthStatTable {
        public static final String AVERAGE_VALUE = "average_value";
        public static final String DATE = "date";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String EXPOSURE = "exposure";
        public static final String EXTENSION = "extension";
        public static final String MAX_VALUE = "max_value";
        public static final String MIN_VALUE = "min_value";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String SSOID = "ssoid";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBHearingHealthStatTable";
        public static final String TIMEZONE = "timezone";
        public static final String TOTAL_DURATION = "total_duration";
        public static final String UPDATED = "updated";
    }

    public static class DBHearingHealthTable {
        public static final String DATA_CREATED_TIMESTAMP = "data_created_timestamp";
        public static final String DB_VALUE = "db_value";
        public static final String DEVICE_NAME = "device_name";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String DISPLAY = "display";
        public static final String DURATION = "duration";
        public static final String EXTENSION = "extension";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String SSOID = "ssoid";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBHearingHealthTable";
        public static final String UPDATED = "updated";
    }

    public static class DBHeartRateDataStatTable {
        public static final String AVERAGE_HR = "average_hr";
        public static final String CLIENT_DATA_ID = "client_data_id";
        public static final String DATE = "date";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String ID = "_id";
        public static final String MAX_HR = "max_hr";
        public static final String METADATA = "metadata";
        public static final String MIN_HR = "min_hr";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String REST_HR = "rest_hr";
        public static final String SLEEP_BASE_HR = "sleep_base_hr";
        public static final String SSOID = "ssoid";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBHeartRateDataStatTable";
        public static final String TIMEZONE = "timezone";
        public static final String UPDATED = "updated";
        public static final String WALK_AVG_HR = "walk_avg_hr";
    }

    public static class DBHeartRateTable {
        public static final String CLIENT_DATA_ID = "client_data_id";
        public static final String DATA_CREATED_TIMESTAMP = "data_created_timestamp";
        public static final String DEVICE_TYPE = "device_type";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String DISPLAY = "display";
        public static final String HEART_RATE_TYPE = "heart_rate_type";
        public static final String HEART_RATE_VALUE = "heart_rate_value";
        public static final String ID = "_id";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String RELIABILITY = "reliability";
        public static final String SSOID = "ssoid";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBHeartRate";
        public static final String UPDATED = "updated";
    }

    public static class DBHeartRateWarningTable {
        public static final String CLIENT_DATA_ID = "client_data_id";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String END_TIMESTAMP = "end_timestamp";
        public static final String ID = "_id";
        public static final String MAX_HEART_RATE = "max_heart_rate";
        public static final String MAX_HEART_RATE_THRESHOLD = "max_heart_rate_threshold";
        public static final String MIN_HEART_RATE = "min_heart_rate";
        public static final String MIN_HEART_RATE_THRESHOLD = "min_heart_rate_threshold";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String SSOID = "ssoid";
        public static final String START_TIMESTAMP = "start_timestamp";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBHeartRateWarning";
        public static final String UPDATED = "updated";
        public static final String WARNING_HEART_RATE_TYPE = "warning_heart_rate_type";
        public static final String WARNING_TYPE = "warning_type";
    }

    public static class DBHrvTable {
        public static final String CLIENT_DATA_ID = "client_data_id";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String DISPLAY = "display";
        public static final String END_TIMESTAMP = "end_timestamp";
        public static final String HRV_TYPE = "hrv_type";
        public static final String HRV_VALUE = "hrv_value";
        public static final String METADATA = "metadata";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String SSOID = "ssoid";
        public static final String START_TIMESTAMP = "start_timestamp";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBHrvTable";
        public static final String UPDATED = "updated";
    }

    public static class DBPhysiqueMeasureAllTable {
        public static final String AGE_RANGE = "age_range";
        public static final String COMPLETE_COUNT = "complete_count";
        public static final String EXTENSION = "extension";
        public static final String GENDER = "gender";
        public static final String LAST_SCORE = "last_score";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String SSOID = "ssoid";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBPhysiqueMeasureAll";
        public static final String TRAIN_CONCLUSION = "train_conclusion";
        public static final String TRAIN_EVALUATION = "train_evaluation";
        public static final String TRAIN_RANK = "train_rank";
        public static final String TRAIN_RESULT = "train_result";
        public static final String TRAIN_SCORE = "train_score";
        public static final String TRAIN_TIME = "train_time";
        public static final String UPDATE_TIMESTAMP = "update_timestamp";
    }

    public static class DBPhysiqueMeasureDetailTable {
        public static final String AGE_RANGE = "age_range";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String EVALUATION_NAME = "evaluation_name";
        public static final String EXTENSION = "extension";
        public static final String GENDER = "gender";
        public static final String LAST_SCORE = "last_score";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String SSOID = "ssoid";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBPhysiqueMeasureDetail";
        public static final String TRAIN_EVALUATION = "train_evaluation";
        public static final String TRAIN_ID = "train_id";
        public static final String TRAIN_PARENT_ID = "train_parent_id";
        public static final String TRAIN_RANK = "train_rank";
        public static final String TRAIN_RESULT = "train_result";
        public static final String TRAIN_SCORE = "train_score";
        public static final String TRAIN_TIME = "train_time";
        public static final String UPDATE_TIMESTAMP = "update_timestamp";
    }

    public static class DBRelaxStatTable {
        public static final String DATE = "date";
        public static final String DISPLAY = "display";
        public static final String EXTENSION = "extension";
        public static final String ID = "_id";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String SSOID = "ssoid";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBRelaxStat";
        public static final String TIMEZONE = "timezone";
        public static final String TOTAL_COUNTS = "total_counts";
        public static final String TOTAL_DURATION = "total_duration";
        public static final String TYPE = "type";
        public static final String UPDATED = "updated";
    }

    public static class DBRelaxTable {
        public static final String CLIENT_DATA_ID = "client_data_id";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String DISPLAY = "display";
        public static final String EXTENSION = "extension";
        public static final String HR_DETAIL = "hr_detail";
        public static final String MAX_HR = "max_hr";
        public static final String MIN_HR = "min_hr";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String PHYSICAL_MENTAL = "physical_mental";
        public static final String PHYSICAL_MENTAL_STATE = "physical_mental_state";
        public static final String RELAX_DURATION = "relax_duration";
        public static final String SSOID = "ssoid";
        public static final String START_TIMESTAMP = "start_timestamp";
        public static final String STRESS_VALUE = "stress_value";
        public static final String SUB_TYPE = "sub_type";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBRelax";
        public static final String TYPE = "type";
        public static final String UPDATED = "updated";
        public static final String VERSION = "version";
    }

    public static class DBSleepDataStatTable {
        public static final String CALIBRATED = "calibrated";
        public static final String CHECKED_SLEEP_SCORE = "checked_sleep_score";
        public static final String CLIENT_DATA_ID = "client_data_id";
        public static final String DATA_VERSION = "data_version";
        public static final String DATE = "date";
        public static final String DAY_FRG_TABLE_NAME = "DBSleepDayFrgStat";
        public static final String DAY_MAIN_TABLE_NAME = "DBSleepMainStat";
        public static final String DAY_PIECE_TABLE_NAME = "DBSleepPiece";
        public static final String DAY_TABLE_NAME = "DBSleepDayStat";
        public static final String DEVICE_TYPE = "device_type";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String END_TIMESTAMP = "end_timestamp";
        public static final String FALL_ASLEEP = "fall_asleep";
        public static final String ID = "_id";
        public static final String METADATA = "metadata";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String REST_IN_TIMESTAMP = "rest_in_timestamp";
        public static final String REST_OUT_TIMESTAMP = "rest_out_timestamp";
        public static final String SLEEP_3_HOURS_BEFOR = "sleep_3_hours_befor";
        public static final String SLEEP_FRG_DATA = "sleep_frg_data";
        public static final String SLEEP_IN_MINUTE = "sleep_in_minute";
        public static final String SLEEP_IN_TIMESTAMP = "sleep_in_timestamp";
        public static final String SLEEP_MAIN_DATA = "sleep_main_data";
        public static final String SLEEP_OUT = "sleep_out";
        public static final String SLEEP_OUT_MINUTE = "sleep_out_minute";
        public static final String SLEEP_OUT_TIMESTAMP = "sleep_out_timestamp";
        public static final String SLEEP_SCORE = "sleep_score";
        public static final String SLEEP_UNIT_DATA = "sleep_unit_data";
        public static final String SOURCE = "source";
        public static final String SSOID = "ssoid";
        public static final String STAGE_SLEEP_END = "stage_sleep_end";
        public static final String STANDARD_TIME = "standard_time";
        public static final String START_TIMESTAMP = "start_timestamp";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBSleepDataStatTable";
        public static final String TIMEZONE = "timezone";
        public static final String TOTAL_DEEP_SLEEP_TIME = "total_deep_sleep_time";
        public static final String TOTAL_LIGHTLY_SLEEP_TIME = "total_lightly_sleep_time";
        public static final String TOTAL_REM_TIME = "total_rem_time";
        public static final String TOTAL_SLEEP_TIME = "total_sleep_time";
        public static final String TOTAL_WAKE_UP_TIME = "total_wake_up_time";
        public static final String TYPE = "type";
        public static final String UPDATED = "updated";
        public static final String WAKE_COUNT = "wake_count";
    }

    public static class DBSleepTable {
        public static final String ALG_ORIGIN_STATE = "alg_origin_state";
        public static final String CLIENT_DATA_ID = "client_data_id";
        public static final String DATA_VERSION = "data_version";
        public static final String DEVICE_TYPE = "device_type";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String DISPLAY = "display";
        public static final String END_TIME = "end_time";
        public static final String ID = "_id";
        public static final String METADATA = "metadata";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String SLEEP_STATE = "sleep_state";
        public static final String SLEEP_TYPE = "sleep_type";
        public static final String SSOID = "ssoid";
        public static final String START_TIME = "start_time";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBSleepTable";
        public static final String UPDATED = "updated";
    }

    public static class DBSpaceInfoTable {
        public static final String CARD_CODE = "card_code";
        public static final String CONTAINER_CODE = "container_code";
        public static final String CONTAINER_TITLE = "container_title";
        public static final String CONTAINER_TYPE = "container_type";
        public static final String DISPLAY_ENDTIME = "display_endTime";
        public static final String DISPLAY_STARTTIME = "display_startTime";
        public static final String ID = "_id";
        public static final String MATERIELLIST = "materielList";
        public static final String MORE_JUMPURL = "more_jumpUrl";
        public static final String MORE_TITLE = "more_title";
        public static final String PAGE_CODE = "page_code";
        public static final String PRIORITY = "priority";
        public static final String STRATEGY_CODE = "strategy_code";
        public static final String TABLE_NAME = "DBSpaceInfo";
    }

    public static class DBSportDataStatTable {
        public static final int CURRENT_DAY_ACTIVITY_TIMES_GOAL = 12;
        public static final int CURRENT_DAY_EXERCISE_DURATION_GOAL = 30;
    }

    public static class DBSportDetailTable {
        public static final String ALTITUDE_OFFSET = "altitude_offset";
        public static final String CALORIES = "calories";
        public static final String CLIENT_DATA_ID = "client_data_id";
        public static final String DATA_VERSION = "data_version";
        public static final String DEVICE_CATEGORY = "device_category";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String DISPLAY = "display";
        public static final String DISTANCE = "distance";
        public static final String END_TIME = "end_time";
        public static final String ID = "_id";
        public static final String MODIFIED_TIME = "modified_time";
        public static final String SPORT_MODE = "sport_mode";
        public static final String SSOID = "ssoid";
        public static final String START_TIME = "start_time";
        public static final String STEPS = "steps";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBSportDataDetail";
        public static final String TIMEZONE = "timezone";
        public static final String UPDATED = "updated";
        public static final String WORKOUT = "workout";
    }

    public static class DBStressDataStatTable {
        public static final String AVERAGE_STRESS = "average_hr";
        public static final String CLIENT_DATA_ID = "client_data_id";
        public static final String DATE = "date";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String HIGH_STRESS_TOTAL_TIME = "high_stress_total_time";
        public static final String ID = "_id";
        public static final String MAX_STRESS = "max_hr";
        public static final String MAX_STRESS_TIMESTAMP = "max_stress_timestamp";
        public static final String METADATA = "metadata";
        public static final String MIDDLE_STRESS_TOTAL_TIME = "middle_stress_total_time";
        public static final String MIN_STRESS = "min_hr";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String NORMAL_STRESS_TOTAL_TIME = "normal_stress_total_time";
        public static final String RELAX_STRESS_TOTAL_TIME = "relax_stress_total_time";
        public static final String SSOID = "ssoid";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBStressDataStatTable";
        public static final String TIMEZONE = "timezone";
        public static final String UPDATED = "updated";
    }

    public static class DBStressTable {
        public static final String CLIENT_DATA_ID = "client_data_id";
        public static final String DATA_CREATED_TIMESTAMP = "data_created_timestamp";
        public static final String DEVICE_NAME = "device_name";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String DISPLAY = "display";
        public static final String ID = "_id";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String RMSSD = "rmssd";
        public static final String SDNN = "sdnn";
        public static final String SSOID = "ssoid";
        public static final String STRESS_TYPE = "stress_type";
        public static final String STRESS_VALUE = "stress_value";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBStressTable";
        public static final String UPDATED = "updated";
    }

    public static class DBThirdPartFitCourseTable {
        public static final String COURSE_DETAIL = "course_detail";
        public static final String COURSE_ID = "course_id";
        public static final String COURSE_NAME = "course_name";
        public static final String COURSE_SOURCE = "course_source";
        public static final String DELETED = "deleted";
        public static final String DELETED_TIMESTAMP = "deleted_timestamp";
        public static final String DIFFICULTY_LEVEL = "difficulty_level";
        public static final String EXTENSION = "extension";
        public static final String FINISH_NUMBER = "finish_number";
        public static final String IMAGE_URL_THUMB = "image_url_thumb";
        public static final String JOIN_TIME = "join_time";
        public static final String LAST_TRAIN_TIME = "last_train_time";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String SPORT_MODE = "sport_mode";
        public static final String SSOID = "ssoid";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBThirdPartFitCourse";
        public static final String THEORY_CALORIE = "theory_calorie";
        public static final String THEORY_DURATION = "theory_duration";
        public static final String TOTAL_CALORIE = "total_calorie";
        public static final String TOTAL_DURATION = "total_duration";
    }

    public static class DBWeightBodyFatTable {
        public static final String BIND_CHANNEL = "bind_channel";
        public static final String BMI = "bmi";
        public static final String BODY_ADVICE_TEXT = "body_advice_text";
        public static final String BODY_STYLE_TEXT = "body_style_text";
        public static final String DELETED = "deleted";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String MEASUREMENT_TIMESTAMP = "measurement_timestamp";
        public static final String METADATA = "metadata";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String OLD_USER_TAG_ID = "old_user_tag_id";
        public static final String OPEN_ID = "open_id";
        public static final String RESISTANCE = "resistance";
        public static final String SN = "sn";
        public static final String SSOID = "ssoid";
        public static final String SUB_ACCOUNT = "sub_account";
        public static final String TABLE_NAME = "DBWeightBodyFatTable";
        public static final String USER_TAG_ID = "user_tag_id";
        public static final String WEIGHT = "weight";
        public static final String WEIGHT_ID = "weight_id";
        public static final String WEIGHT_STATUS = "weight_status";
    }

    public static class DisturbSleep {
        public static final String APP_NAME = "app_name";
        public static final String DATE = "date";
        public static final String LUNCH_COUNT = "lunch_count";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String PACKAGE_NAME = "package_name";
        public static final String SSOID = "ssoid";
        public static final String START_TIMESTAMP = "start_timestamp";
        public static final String STAT_TABLE_NAME = "DBDisturbSleepStat";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBDisturbSleep";
        public static final String TIMEZONE = "timezone";
        public static final String USE_TIME = "use_time";
    }

    public static class ECGRecordTable {
        public static final String AAC_DATA = "aac_data";
        public static final String AAC_START_TIMESTAMP = "aac_start_timestamp";
        public static final String APPVERSION = "app_version";
        public static final String AVG_HEART_RATE = "avg_heart_rate";
        public static final String CLIENT_DATA_ID = "client_data_id";
        public static final String DATA = "data";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String DEVICE_VERSION = "device_version";
        public static final String DISPLAY = "display";
        public static final String ECGAPPVERSION = "ecg_app_version";
        public static final String ECGRESULTID = "ecg_result_id";
        public static final String ECGRESULTNAME = "ecg_result_name";
        public static final String ECG_ID = "ecg_id";
        public static final String ECG_START_TIMESTAMP = "ecg_start_timestamp";
        public static final String END_TIME_STAMP = "end_time_stamp";
        public static final String EXPERT_INTERPRETATION = "expert_interpretation";
        public static final String HAND = "hand";
        public static final String ID = "_id";
        public static final String MAX_HEART_RATE = "max_heart_rate";
        public static final String MODIFIED_TIME_STAMP = "modified_time_stamp";
        public static final String PPG_DATA = "ppg_data";
        public static final String SSOID = "ssoid";
        public static final String START_TIME_STAMP = "start_time_stamp";
        public static final String SYMPTOMS = "symptoms";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBECGRecord";
        public static final String USERINFO = "user_info";
        public static final String VERSION = "version";
    }

    public static class HealthArchiveRecordTable {
        public static final String AGE = "age";
        public static final String ANALYSIS = "analysis";
        public static final String ANALYSIS_TIMESTAMP = "analysis_timestamp";
        public static final String CLIENT_FILE_LIST = "client_file_list";
        public static final String DATA_CREATED_TIMESTAMP = "data_created_timestamp";
        public static final String DELETED = "deleted";
        public static final String DOC_ID = "doc_id";
        public static final String FILE_SOURCE = "file_source";
        public static final String GUESS_QUESTIONS = "guess_questions";
        public static final String IMAGE_URL = "image_url";
        public static final String INSTITUTE = "institute";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String NAME = "name";
        public static final String ORIGINAL_TITLE = "original_title";
        public static final String OWNER = "owner";
        public static final String SEX = "gender";
        public static final String SIMPLIFY_TITLE = "simplify_title";
        public static final String SSOID = "ssoid";
        public static final String STRUCT_DATA = "struct_data";
        public static final String SUGGESTION = "suggestion";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBHealthArchiveRecord";
        public static final String TAG = "tag";
        public static final String TYPE = "type";
        public static final String UPDATED = "updated";
        public static final String UPLOAD_TIMESTAMP = "upload_timestamp";
    }

    public static class HealthIndicatorStatTable {
        public static final String ANALYSIS = "analysis";
        public static final String ANALYSIS_TIMESTAMP = "analysis_timestamp";
        public static final String DATA_ID = "data_id";
        public static final String DELETED = "deleted";
        public static final String GUESS_QUESTIONS = "guess_questions";
        public static final String INDICATOR_NAME = "indicator_name";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String OWNER = "owner";
        public static final String SSOID = "ssoid";
        public static final String STATE = "state";
        public static final String SUGGESTION = "suggestion";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBHealthIndicatorStat";
        public static final String TAG = "tag";
        public static final String TREND_LIST = "trend_list";
        public static final String UPDATED = "updated";
    }

    public static class PhysicalFitnessTable {
        public static final String AEROBIC_LEVEL = "aerobic_level";
        public static final String ANAEROBIC_LEVEL = "anaerobic_level";
        public static final String CHECKSUM = "checksum";
        public static final String CHECKSUM_01 = "checksum_01";
        public static final String CLIENT_DATA_ID = "client_data_id";
        public static final String DISTANCE_KM_MAX = "distance_km_max";
        public static final String HEART_RATE_AVG = "heart_rate_avg";
        public static final String HEART_RATE_MAX = "heart_rate_max";
        public static final String HEART_RATE_MIN = "heart_rate_min";
        public static final String HEYTAP_LEVEL = "heytap_level";
        public static final String ID = "_id";
        public static final String MODIFIED_TIME_STAMP = "modified_Time_stamp";
        public static final String PREV_AEROBIC_PTC = "prev_aerobic_ptc";
        public static final String PREV_ANAEROBIC_PTC = "prev_anaerobic_ptc";
        public static final String SSOID = "ssoid";
        public static final String STAMINA_AEROBIC_END = "stamina_aerobic_end";
        public static final String STAMINA_AEROBIC_MAX_USE = "stamina_aerobic_max_use";
        public static final String STAMINA_CHANGE = "stamina_change";
        public static final String STAMINA_END = "stamina_end";
        public static final String STAMINA_LEVEL = "stamina_level";
        public static final String TABLE_NAME = "DBPhysicalFitness";
        public static final String TRAINING_EFFECT_AEROBIC = "training_effect_aerobic";
        public static final String TYPE_ID = "type_id";
        public static final String USER_WORKOUT_ID = "user_workout_id";
        public static final String VO2_MAX = "vo2_max";
        public static final String WORKOUT_STATUS = "workout_status";
    }

    public static class RecoveryHeartRate {
        public static final String DEVICE_CATEGORY = "device_category";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String END_TIMESTAMP = "end_timestamp";
        public static final String RECOVERY_HEART_RATE = "recovery_heart_rate";
        public static final String SPORT_MODE = "sport_mode";
        public static final String SSOID = "ssoid";
        public static final String START_TIMESTAMP = "start_timestamp";
        public static final String TABLE_NAME = "DBRecoveryHeartRate";
        public static final String VERSION = "version";
    }

    public static class SensorOsaTable {
        public static final String DATA_CREATED_TIMESTAMP = "data_created_timestamp";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String DISPLAY = "display";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String SSOID = "ssoid";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBSensorOsa";
        public static final String TYPE = "type";
        public static final String UPDATED = "updated";
        public static final String VALUE = "value";
    }

    public static class SleepIndexTable {
        public static final String AVG_SLEEP_BREATH_RANGE_HIGH = "avg_sleep_breath_range_high";
        public static final String AVG_SLEEP_BREATH_RANGE_LOW = "avg_sleep_breath_range_low";
        public static final String AVG_SLEEP_HEART_RATE = "avg_sleep_heart_rate";
        public static final String AVG_SLEEP_SPO2 = "avg_sleep_spo2";
        public static final String BASAL_BREATHE = "basal_breathe";
        public static final String BASAL_HRV = "basal_hrv";
        public static final String BREATHE_REASONABLE_RANGE_HIGH = "breathe_reasonable_range_high";
        public static final String BREATHE_REASONABLE_RANGE_LOW = "breathe_reasonable_range_low";
        public static final String DATA_CREATED_TIMESTAMP = "data_created_timestamp";
        public static final String DEVICE_NAME = "device_name";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String HAS_HEART_RATE_WARNING = "has_heart_rate_warning";
        public static final String HEART_RATE_REASONABLE_RANGE_HIGH = "heart_rate_reasonable_range_high";
        public static final String HEART_RATE_REASONABLE_RANGE_LOW = "heart_rate_reasonable_range_low";
        public static final String HEART_RATE_WARNING_LABEL = "heart_rate_warning_label";
        public static final String HRV_REASONABLE_RANGE_HIGH = "hrv_reasonable_range_high";
        public static final String HRV_REASONABLE_RANGE_LOW = "hrv_reasonable_range_low";
        public static final String MAX_HRV = "max_hrv";
        public static final String MIN_HRV = "min_hrv";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String SLEEP_BED_TIME_DATA = "sleep_bed_time_data";
        public static final String SLEEP_HEART_RATE_RANGE_HIGH = "sleep_heart_rate_range_high";
        public static final String SLEEP_HEART_RATE_RANGE_LOW = "sleep_heart_rate_range_low";
        public static final String SLEEP_RECOVERY_DIFF_VALUE = "sleep_recovery_diff_value";
        public static final String SLEEP_RECOVERY_RATE = "sleep_recovery_rate";
        public static final String SSOID = "ssoid";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBSleepIndex";
        public static final String UPDATED = "updated";
    }

    public static class SnoreEnvNoiseTable {
        public static final String DATA_CREATED_TIMESTAMP = "data_created_timestamp";
        public static final String DEVICE_ID = "device_id";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String DISPLAY = "display";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String RECORD_END_TIMESTAMP = "record_end_timestamp";
        public static final String RECORD_START_TIMESTAMP = "record_start_timestamp";
        public static final String SSOID = "ssoid";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBSnoreEnvNoise";
        public static final String UPDATED = "updated";
        public static final String VALUE = "value";
    }

    public static class SnoreFeatureTable {
        public static final String DEVICE_ID = "device_id";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String DISPLAY = "display";
        public static final String FEATURES = "features";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String RECORD_END_TIMESTAMP = "record_end_timestamp";
        public static final String RECORD_START_TIMESTAMP = "record_start_timestamp";
        public static final String SNORE_END_TIMESTAMP = "snore_end_timestamp";
        public static final String SNORE_START_TIMESTAMP = "snore_start_timestamp";
        public static final String SSOID = "ssoid";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBSnoreFeature";
        public static final String UPDATED = "updated";
    }

    public static class Spo2WarningTable {
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String END_TIMESTAMP = "end_timestamp";
        public static final String HIGHEST_VALUE = "highest_value";
        public static final String LOWEST_VALUE = "lowest_value";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String SSOID = "ssoid";
        public static final String START_TIMESTAMP = "start_timestamp";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBSpo2Warning";
        public static final String UPDATED = "updated";
    }

    public static class TumbleRecord {
        public static final String DATA_CREATED_TIMESTAMP = "data_created_timestamp";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String DISPLAY = "display";
        public static final String METADATA = "metadata";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String SSOID = "ssoid";
        public static final String STATE = "state";
        public static final String SYNC_STATUS = "sync_status";
        public static final String TABLE_NAME = "DBTumbleRecord";
        public static final String UPDATED = "updated";
    }

    public static class UserBoundDeviceTable {
        public static final String ANDROID_VERSION = "android_version";
        public static final String BASEBAND_VERSION = "baseband_version";
        public static final String BIND_TIME = "bind_time";
        public static final String BLUETOOTH_ADDRESS = "bluetooth_address";
        public static final String CREATE_TIME = "create_time";
        public static final String DEVICE_NAME = "device_name";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String ID = "_id";
        public static final String IMEI = "imei";
        public static final String KERNEL_VERSION = "kernel_version";
        public static final String MODEL = "model";
        public static final String OPERATOR = "operator";
        public static final String OS_VERSION = "os_version";
        public static final String ROM = "rom";
        public static final String SERIAL_NUMBER = "serial_number";
        public static final String SSOID = "ssoid";
        public static final String TABLE_NAME = "DBUserBoundDevice";
        public static final String VERSION_NUMBER = "version_number";
        public static final String WIRELESSLAN_ADDRESS = "wirelessLan_address";
        public static final String guid = "guid";
    }

    public static class UserVirtualAccount {
        public static final String BIND_STATUS = "bind_status";
        public static final String CREATE_TIMESTAMP = "create_timestamp";
        public static final String DEVICE_NAME = "device_name";
        public static final String DEVICE_UNIQUE_ID = "device_unique_id";
        public static final String MODIFIED_TIMESTAMP = "modified_timestamp";
        public static final String NICK_NAME = "nick_name";
        public static final String REAL_SSOID = "real_ssoid";
        public static final String SSOID = "ssoid";
        public static final String TABLE_NAME = "DBUserVirtualAccount";
        public static final String VIRTUAL_SSOID = "virtual_ssoid";
    }
}
