package com.heytap.health.device_app_store.impl.connect.msgs.request;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppCommandMsg;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppInfo;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$AppListInfo;
import com.oplus.aiunit.vision.ft9;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i7;
import java.util.ArrayList;
import java.util.List;

@Keep
/* loaded from: classes10.dex */
public class AppListInfoMsg extends i7<WatchAppProto$AppListInfo> {
    private List<WatchAppProto$AppInfo> mAppInfos;
    private int mCurrentCount;
    private int mTotalCount;

    public AppListInfoMsg(ft9<WatchAppProto$AppListInfo> ft9Var) {
        super(3, ft9Var);
        setBodyMd5(getAppListMd5());
        this.mAppInfos = new ArrayList();
    }

    private void addAppInfoList(WatchAppProto$AppListInfo watchAppProto$AppListInfo) {
        List<WatchAppProto$AppInfo> appInfoList = watchAppProto$AppListInfo.getAppInfoList();
        if (appInfoList != null) {
            this.mAppInfos.addAll(appInfoList);
        }
    }

    private void assembleMsgs(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg, String str) {
        WatchAppProto$AppListInfo watchAppProtoType = getWatchAppProtoType(watchAppProto$AppCommandMsg);
        this.mTotalCount = watchAppProtoType.getTotalCount();
        int pageCount = this.mCurrentCount + watchAppProtoType.getPageCount();
        this.mCurrentCount = pageCount;
        if (pageCount < this.mTotalCount) {
            addAppInfoList(watchAppProtoType);
        } else {
            responseData(watchAppProtoType, str);
        }
    }

    private static String getAppListMd5() {
        return hnh.l().t("bundle_sp_list_md5");
    }

    private void responseData(WatchAppProto$AppListInfo watchAppProto$AppListInfo, String str) {
        if (this.mResponse != null) {
            addAppInfoList(watchAppProto$AppListInfo);
            WatchAppProto$AppListInfo.Builder builderNewBuilder = WatchAppProto$AppListInfo.newBuilder();
            builderNewBuilder.setTotalCount(this.mTotalCount);
            builderNewBuilder.addAllAppInfo(this.mAppInfos);
            WatchAppProto$AppListInfo watchAppProto$AppListInfoBuild = builderNewBuilder.build();
            saveLocal(new Gson().toJson(this.mAppInfos), str);
            this.mResponse.onSuccess(watchAppProto$AppListInfoBuild);
        }
    }

    private void responseFromLocal() {
        List list = (List) new Gson().fromJson(hnh.l().t("bundle_sp_list_app"), new TypeToken<List<WatchAppProto$AppInfo>>() { // from class: com.heytap.health.device_app_store.impl.connect.msgs.request.AppListInfoMsg.1
        }.getType());
        if (this.mResponse != null) {
            WatchAppProto$AppListInfo.Builder builderNewBuilder = WatchAppProto$AppListInfo.newBuilder();
            builderNewBuilder.setTotalCount(list.size());
            builderNewBuilder.addAllAppInfo(list);
            this.mResponse.onSuccess(builderNewBuilder.build());
        }
    }

    private void saveLocal(String str, String str2) {
        hnh.l().B("bundle_sp_list_md5", str2);
        hnh.l().B("bundle_sp_list_app", str);
    }

    @Override // com.oplus.aiunit.vision.i7
    public boolean isHasNext() {
        return this.mCurrentCount != this.mTotalCount;
    }

    @Override // com.oplus.aiunit.vision.i7, com.oplus.aiunit.vision.z6
    public void onMsgDispatch(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg) {
        String bodyMd5 = watchAppProto$AppCommandMsg.getHeader().getBodyMd5();
        if (TextUtils.equals(bodyMd5, getAppListMd5())) {
            responseFromLocal();
        } else {
            assembleMsgs(watchAppProto$AppCommandMsg, bodyMd5);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.oplus.aiunit.vision.i7
    public WatchAppProto$AppListInfo getWatchAppProtoType(WatchAppProto$AppCommandMsg watchAppProto$AppCommandMsg) {
        return watchAppProto$AppCommandMsg.getBody().getAppListInfo();
    }
}
