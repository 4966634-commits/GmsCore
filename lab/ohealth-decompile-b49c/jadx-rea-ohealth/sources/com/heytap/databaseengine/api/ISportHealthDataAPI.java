package com.heytap.databaseengine.api;

import androidx.annotation.Keep;
import com.heytap.databaseengine.model.AccountInfo;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SpaceInfo;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.UserPreference;
import com.heytap.databaseengine.option.DataDeleteOption;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataSyncOption;
import com.oplus.aiunit.vision.ocd;
import java.util.List;

@Keep
/* loaded from: classes8.dex */
public interface ISportHealthDataAPI {
    void clearFriendData(String str, int i);

    ocd<CommonBackBean> deleteSportHealthData(DataDeleteOption dataDeleteOption);

    ocd<CommonBackBean> deleteTrackTemp(String str);

    ocd<CommonBackBean> deleteUserBoundDevice(String str, String str2);

    ocd<CommonBackBean> deleteUserDbData(String str);

    ocd<CommonBackBean> getDeviceInfo(List<String> list);

    ocd<CommonBackBean> getMaxModifiedTimestamp(String str, long j, long j2, int i);

    ocd<CommonBackBean> getUserBoundDevices(String str);

    ocd<CommonBackBean> getUserGoalInfo(String str, int i);

    ocd<CommonBackBean> getUserInfo(String str);

    ocd<CommonBackBean> getUserPreference(String str, String str2);

    ocd<CommonBackBean> getUserPreferenceNew(String str, String str2, String str3, boolean z);

    ocd<CommonBackBean> insertFitData(DataInsertOption dataInsertOption);

    ocd<CommonBackBean> insertSportHealthData(DataInsertOption dataInsertOption);

    ocd<CommonBackBean> insertTrackTemp(DataInsertOption dataInsertOption);

    ocd<CommonBackBean> login(AccountInfo accountInfo);

    ocd<CommonBackBean> logout(AccountInfo accountInfo);

    void onDeviceConnectChanged(int i);

    ocd<CommonBackBean> querySpaceByPageCode(String str, String str2);

    ocd<CommonBackBean> reSetUserDataSyncStatus(String str);

    ocd<CommonBackBean> readDBDataToFile(String str, List<String> list);

    ocd<CommonBackBean> readSportHealthData(DataReadOption dataReadOption);

    ocd<CommonBackBean> readTrackTemp(String str);

    ocd<CommonBackBean> saveDBToDataFromFile(String str, String str2);

    ocd<CommonBackBean> setUserGoalInfo(List<UserGoalInfo> list);

    ocd<CommonBackBean> setUserInfo(UserInfo userInfo);

    ocd<CommonBackBean> setUserPreference(UserPreference userPreference);

    ocd<CommonBackBean> setUserPreference(UserPreference userPreference, boolean z);

    ocd<CommonBackBean> synCloud(DataSyncOption dataSyncOption);

    void syncFriendData(String str, long j, long j2, int i);

    ocd<CommonBackBean> updateSpaceInfo(String str, String str2, List<SpaceInfo> list);
}
