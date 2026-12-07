package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.callback.ICommonListener;
import com.heytap.databaseengine.callback.IDataOperateListener;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.UserPreference;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBUserGoalInfo;
import com.heytap.databaseengineservice.db.table.DBUserInfo;
import com.heytap.databaseengineservice.db.table.DBUserPreference;
import com.heytap.databaseengineservice.db.table.sunshine.DBSunshineStat;
import com.heytap.databaseengineservice.db.table.weight.DBFamilyMemberInfo;
import com.heytap.health.base.router.health.IHCDataShareService;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.qq9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0012\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00112\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0019\u001a\u00020\f2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u001aJ1\u0010\u001d\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ9\u0010%\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020!2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010$\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b%\u0010&J3\u0010(\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010'\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00112\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b(\u0010)JE\u0010,\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010'\u001a\u0004\u0018\u00010\u000f2\b\u0010*\u001a\u0004\u0018\u00010\u000f2\u0006\u0010+\u001a\u00020!2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00112\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b,\u0010-J1\u00105\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u000fH\u0002¢\u0006\u0004\b5\u00106J'\u00108\u001a\u00020\u001b2\u0006\u00107\u001a\u0002002\u0006\u00101\u001a\u0002002\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b8\u00109J'\u0010:\u001a\u00020\u001b2\u0006\u00107\u001a\u0002002\u0006\u00101\u001a\u0002002\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b:\u00109J'\u0010;\u001a\u00020\u001b2\u0006\u00107\u001a\u0002002\u0006\u00101\u001a\u0002002\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b;\u00109J'\u0010<\u001a\u00020\u001b2\u0006\u00107\u001a\u0002002\u0006\u00101\u001a\u0002002\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b<\u00109J\u0019\u0010=\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b=\u0010>J\u0019\u0010?\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b?\u0010>J!\u0010@\u001a\u00020\u00152\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b@\u0010AJ+\u0010D\u001a\u00020\f2\u0006\u0010B\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010C\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\bD\u0010ER\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010F¨\u0006H"}, d2 = {"Lcom/oplus/aiunit/vision/p6o;", "", "<init>", "()V", "Lcom/heytap/databaseengine/model/UserInfo;", "userInfo", "Lcom/heytap/databaseengine/callback/IDataOperateListener;", "listener", "Lcom/oplus/aiunit/vision/u6o;", "userInfoDao", "Landroid/content/Context;", "mContext", "", "f", "(Lcom/heytap/databaseengine/model/UserInfo;Lcom/heytap/databaseengine/callback/IDataOperateListener;Lcom/oplus/aiunit/vision/u6o;Landroid/content/Context;)V", "", "ssoid", "Lcom/heytap/databaseengine/callback/ICommonListener;", "j", "(Ljava/lang/String;Lcom/heytap/databaseengine/callback/ICommonListener;Lcom/oplus/aiunit/vision/u6o;)V", "", "Lcom/heytap/databaseengine/model/UserGoalInfo;", "userGoalInfos", "Lcom/oplus/aiunit/vision/g6o;", "userGoalInfoDao", "e", "(Ljava/util/List;Lcom/heytap/databaseengine/callback/IDataOperateListener;Lcom/oplus/aiunit/vision/g6o;Landroid/content/Context;)V", "", "goalType", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;ILcom/heytap/databaseengine/callback/ICommonListener;Lcom/oplus/aiunit/vision/g6o;)V", "Lcom/heytap/databaseengine/model/UserPreference;", "userPreference", "", "needNotifyChange", "Lcom/oplus/aiunit/vision/s7o;", "userPreferenceDao", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/databaseengine/model/UserPreference;ZLcom/heytap/databaseengine/callback/IDataOperateListener;Lcom/oplus/aiunit/vision/s7o;Landroid/content/Context;)V", "key", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/databaseengine/callback/ICommonListener;Lcom/oplus/aiunit/vision/s7o;)V", "module", "hasPushToCloud", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/heytap/databaseengine/callback/ICommonListener;Lcom/oplus/aiunit/vision/s7o;)V", "Lcom/heytap/databaseengineservice/db/table/weight/DBFamilyMemberInfo;", "dbFamilyMemberInfo", "Lcom/heytap/databaseengineservice/db/table/DBUserInfo;", "dbUserInfo", "Lcom/oplus/aiunit/vision/xe7;", "familyMemberInfoDao", "actionMsg", "k", "(Lcom/heytap/databaseengineservice/db/table/weight/DBFamilyMemberInfo;Lcom/heytap/databaseengineservice/db/table/DBUserInfo;Lcom/oplus/aiunit/vision/xe7;Ljava/lang/String;)V", "userInfo1", "o", "(Lcom/heytap/databaseengineservice/db/table/DBUserInfo;Lcom/heytap/databaseengineservice/db/table/DBUserInfo;Lcom/oplus/aiunit/vision/u6o;)I", "n", "d", "c", "g", "(Lcom/heytap/databaseengine/model/UserInfo;)V", CmcdData.STREAMING_FORMAT_HLS, CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;I)Lcom/heytap/databaseengine/model/UserGoalInfo;", "context", "targetDurationValue", TtmlNode.TAG_P, "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/util/List;", "mBlanketDataReturn", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUserHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserHelper.kt\ncom/heytap/databaseengineservice/servicehelper/UserHelper\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,836:1\n37#2:837\n36#2,3:838\n*S KotlinDebug\n*F\n+ 1 UserHelper.kt\ncom/heytap/databaseengineservice/servicehelper/UserHelper\n*L\n623#1:837\n623#1:838,3\n*E\n"})
/* loaded from: classes8.dex */
public final class p6o {

    @NotNull
    public static final p6o a = new p6o();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<Object> mBlanketDataReturn = new ArrayList();

    public final void a(@Nullable String ssoid, @Nullable String key, @Nullable ICommonListener listener, @NotNull s7o userPreferenceDao) {
        String str;
        DBUserPreference dBUserPreferenceF;
        Intrinsics.checkNotNullParameter(userPreferenceDao, "userPreferenceDao");
        try {
            if (ssoid == null || key == null) {
                xwa.a(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
                return;
            }
            s8o.g(ssoid, key, null, false, userPreferenceDao);
            ArrayList arrayList = new ArrayList();
            if (s8o.f(ssoid) || s8o.k(key)) {
                str = key;
                dBUserPreferenceF = userPreferenceDao.f(ssoid, str);
            } else {
                str = key;
                dBUserPreferenceF = userPreferenceDao.f(ssoid, (String) StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null).get(1));
            }
            UserPreference userPreferenceJ = rw4.a.j(dBUserPreferenceF);
            wm4.c("UserHelper", "getUserPreference: " + userPreferenceJ + ", key is " + str);
            if (userPreferenceJ == null) {
                wm4.d("UserHelper", "getUserPreference from db is null");
                xwa.a(listener, 101002, arrayList);
            } else {
                userPreferenceJ.setKey(str);
                arrayList.add(userPreferenceJ);
                xwa.d(listener, 0, arrayList);
            }
        } catch (Exception e) {
            wm4.b("UserHelper", "getUserPreference e = " + e.getMessage());
            xwa.a(listener, 101002, mBlanketDataReturn);
        }
    }

    public final void b(@Nullable String ssoid, @Nullable String key, @Nullable String module, boolean hasPushToCloud, @Nullable ICommonListener listener, @NotNull s7o userPreferenceDao) {
        String str;
        DBUserPreference dBUserPreferenceF;
        Intrinsics.checkNotNullParameter(userPreferenceDao, "userPreferenceDao");
        try {
            if (ssoid == null || key == null) {
                xwa.a(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
                return;
            }
            s8o.g(ssoid, key, module, hasPushToCloud, userPreferenceDao);
            if (module != null && module.length() != 0) {
                List<DBUserPreference> listE = userPreferenceDao.e(ssoid, module);
                List<DBUserPreference> list = listE;
                if (list != null && !list.isEmpty()) {
                    xwa.d(listener, 0, rw4.a.n(listE));
                    return;
                }
                wm4.d("UserHelper", "getUserPreferenceNew from db is null!");
                xwa.a(listener, 101002, mBlanketDataReturn);
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (s8o.f(ssoid) || s8o.k(key)) {
                str = key;
                dBUserPreferenceF = userPreferenceDao.f(ssoid, str);
            } else {
                str = key;
                dBUserPreferenceF = userPreferenceDao.f(ssoid, (String) StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null).get(1));
            }
            UserPreference userPreferenceJ = rw4.a.j(dBUserPreferenceF);
            wm4.c("UserHelper", "getUserPreferenceNew: " + userPreferenceJ + ", key is " + str);
            if (userPreferenceJ == null) {
                wm4.d("UserHelper", "getUserPreferenceNew from db is null!");
                xwa.a(listener, 101002, arrayList);
            } else {
                userPreferenceJ.setKey(str);
                arrayList.add(userPreferenceJ);
                xwa.d(listener, 0, arrayList);
            }
        } catch (Exception e) {
            wm4.b("UserHelper", "getUserPreferenceNew e = " + e.getMessage());
            xwa.a(listener, 101002, mBlanketDataReturn);
        }
    }

    public final int c(DBUserInfo userInfo1, DBUserInfo dbUserInfo, u6o userInfoDao) {
        dbUserInfo.setUserInfoId(userInfo1.getUserInfoId());
        int iA = userInfoDao.a(dbUserInfo);
        q42 q42Var = q42.a;
        qq9.c cVarI = q42Var.i();
        qq9.c cVarI2 = q42Var.i();
        String ssoid = dbUserInfo.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        cVarI.r(cVarI2.e(ssoid) + q42Var.i().I(), dbUserInfo.getGuideStatus());
        return iA;
    }

    public final int d(DBUserInfo userInfo1, DBUserInfo dbUserInfo, u6o userInfoDao) {
        dbUserInfo.setUserInfoId(userInfo1.getUserInfoId());
        dbUserInfo.setHeight(userInfo1.getHeight());
        dbUserInfo.setWeight(userInfo1.getWeight());
        dbUserInfo.setSex(userInfo1.getSex());
        dbUserInfo.setBirthday(userInfo1.getBirthday());
        dbUserInfo.setBloodPressureType(userInfo1.getBloodPressureType());
        dbUserInfo.setModifiedTime(userInfo1.getModifiedTime());
        int iA = userInfoDao.a(dbUserInfo);
        q42 q42Var = q42.a;
        qq9.c cVarI = q42Var.i();
        qq9.c cVarI2 = q42Var.i();
        String ssoid = dbUserInfo.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        cVarI.r(cVarI2.e(ssoid) + q42Var.i().I(), dbUserInfo.getGuideStatus());
        return iA;
    }

    public final void e(@Nullable List<? extends UserGoalInfo> userGoalInfos, @Nullable IDataOperateListener listener, @NotNull g6o userGoalInfoDao, @NotNull Context mContext) {
        int i;
        Intrinsics.checkNotNullParameter(userGoalInfoDao, "userGoalInfoDao");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        try {
            List<? extends UserGoalInfo> list = userGoalInfos;
            if (list != null && !list.isEmpty()) {
                wm4.c("UserHelper", "insertUserGoalInfo userGoalInfos: " + userGoalInfos);
                List<DBUserGoalInfo> listE = rw4.a.e(userGoalInfos);
                List<DBUserGoalInfo> list2 = listE;
                int i2 = 0;
                if (list2 == null || list2.isEmpty()) {
                    i = 0;
                } else {
                    int i3 = 0;
                    for (DBUserGoalInfo dBUserGoalInfo : listE) {
                        String ssoid = dBUserGoalInfo.getSsoid();
                        int type = dBUserGoalInfo.getType();
                        s9k s9kVarA = s9k.INSTANCE.a();
                        String value = dBUserGoalInfo.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        s9kVarA.e(ssoid, type, value);
                        if (CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(i2), 5, 9, 10, 8, 7, 6}).contains(Integer.valueOf(type))) {
                            String value2 = dBUserGoalInfo.getValue();
                            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                            dBUserGoalInfo.setValue(String.valueOf(Integer.parseInt(value2)));
                        } else {
                            dBUserGoalInfo.setValue(dBUserGoalInfo.getValue());
                        }
                        String value3 = dBUserGoalInfo.getValue();
                        z4d.h().s(value3, ssoid, type, CollectionsKt.listOf((Object[]) new Integer[]{-2, -4, -3}));
                        zx4.f(dBUserGoalInfo, 1);
                        DBUserGoalInfo dBUserGoalInfoE = userGoalInfoDao.e(ssoid, type);
                        wm4.c("UserHelper", "insertUserGoalInfo: dbUserGoalInfo is " + dBUserGoalInfo);
                        wm4.c("UserHelper", "insertUserGoalInfo: oldDBUserGoalInfo in db is " + dBUserGoalInfoE);
                        if (dBUserGoalInfoE == null) {
                            dBUserGoalInfo.setSyncStatus(0);
                            userGoalInfoDao.g(dBUserGoalInfo);
                        } else if (cgl.i(dBUserGoalInfoE.getValue(), dBUserGoalInfo.getValue()) || dBUserGoalInfoE.getDeadLine() != dBUserGoalInfo.getDeadLine()) {
                            dBUserGoalInfoE.setValue(dBUserGoalInfo.getValue());
                            dBUserGoalInfoE.setDeadLine(dBUserGoalInfo.getDeadLine());
                            dBUserGoalInfoE.setSyncStatus(0);
                            dBUserGoalInfoE.setModifiedTime(dBUserGoalInfo.getModifiedTime());
                            if (userGoalInfoDao.f(dBUserGoalInfoE) != 1) {
                                i3 = ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT_VALUE;
                            }
                        }
                        if (1 == type) {
                            z12.w(mContext, 1, value3);
                        }
                        i2 = 0;
                    }
                    hy4 hy4Var = hy4.a;
                    hy4Var.f(4, 0);
                    hy4Var.f(1, 0);
                    i = i3;
                }
                xwa.b(listener, i, mBlanketDataReturn);
                return;
            }
            wm4.d("UserHelper", "insertUserGoalInfo(), param is wrong!");
            xwa.b(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
        } catch (Exception e) {
            wm4.b("UserHelper", "insert user goal info e = " + e.getMessage());
            xwa.b(listener, 101001, mBlanketDataReturn);
        }
    }

    public final void f(@Nullable UserInfo userInfo, @Nullable IDataOperateListener listener, @NotNull u6o userInfoDao, @NotNull Context mContext) {
        String ssoid;
        Intrinsics.checkNotNullParameter(userInfoDao, "userInfoDao");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        try {
            int[] iArr = {0};
            if (userInfo != null && (ssoid = userInfo.getSsoid()) != null && ssoid.length() != 0) {
                String height = userInfo.getHeight();
                boolean z = (height == null || height.length() == 0 || !cgl.v(userInfo.getHeight()) || Intrinsics.areEqual("0", userInfo.getHeight())) ? false : true;
                String weight = userInfo.getWeight();
                boolean z2 = (weight == null || weight.length() == 0 || !cgl.v(userInfo.getWeight()) || Intrinsics.areEqual("0", userInfo.getWeight())) ? false : true;
                g(userInfo);
                if (pao.l(userInfo)) {
                    wm4.d("UserHelper", "insertUserInfo() validator fail!");
                    xwa.b(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
                    return;
                }
                DBUserInfo dBUserInfoC = rw4.a.c(userInfo);
                if (dBUserInfoC == null) {
                    wm4.d("UserHelper", "insertUserInfo() to db object is null");
                    xwa.b(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
                    return;
                }
                q42 q42Var = q42.a;
                qq9.c cVarI = q42Var.i();
                String strJ = q42Var.i().j();
                String sex = userInfo.getSex();
                if (sex == null) {
                    sex = "";
                }
                cVarI.put(strJ, sex);
                qq9.c cVarI2 = q42Var.i();
                String strC = q42Var.i().C();
                String birthday = userInfo.getBirthday();
                if (birthday == null) {
                    birthday = "";
                }
                cVarI2.put(strC, birthday);
                DBUserInfo dBUserInfoQuery = userInfoDao.query(dBUserInfoC.getSsoid());
                zx4.g(dBUserInfoQuery, 2);
                if (z) {
                    if (cgl.i(userInfo.getHeight(), dBUserInfoQuery != null ? dBUserInfoQuery.getHeight() : null)) {
                        z = true;
                    }
                }
                if (z2) {
                    if (cgl.i(userInfo.getWeight(), dBUserInfoQuery != null ? dBUserInfoQuery.getWeight() : null)) {
                        z2 = true;
                    }
                }
                zx4.g(dBUserInfoC, 1);
                zx4.g(dBUserInfoQuery, 1);
                xe7 xe7VarJ = AppDatabase.M(mContext).J();
                DBFamilyMemberInfo dBFamilyMemberInfoB = xe7VarJ.b(dBUserInfoC.getSsoid(), 0);
                wm4.a("UserHelper", "insertUserInfo query dbFamilyMemberInfo: " + dBFamilyMemberInfoB);
                wm4.c("UserHelper", "insertUserInfo: insert data is " + dBUserInfoC);
                wm4.c("UserHelper", "insertUserInfo: db data is " + dBUserInfoQuery);
                if (dBUserInfoQuery != null) {
                    wm4.c("UserHelper", "insertUserInfo: updateList");
                    if (cgl.i(dBUserInfoQuery.getHeight(), dBUserInfoC.getHeight()) || cgl.i(dBUserInfoQuery.getSex(), dBUserInfoC.getSex()) || cgl.i(dBUserInfoQuery.getBirthday(), dBUserInfoC.getBirthday())) {
                        wm4.c("UserHelper", "insertUserInfo: recalculate static cal");
                        Integer[] numArr = cgl.c;
                        r5l.k(mContext, dBUserInfoC, null, CollectionsKt.listOf(Arrays.copyOf(numArr, numArr.length)));
                    }
                    int insertDataType = userInfo.getInsertDataType();
                    int iO = insertDataType != 0 ? insertDataType != 1 ? insertDataType != 2 ? insertDataType != 3 ? 0 : o(dBUserInfoQuery, dBUserInfoC, userInfoDao) : n(dBUserInfoQuery, dBUserInfoC, userInfoDao) : d(dBUserInfoQuery, dBUserInfoC, userInfoDao) : c(dBUserInfoQuery, dBUserInfoC, userInfoDao);
                    cgl.H(mContext, dBUserInfoC.getSsoid());
                    if (iO != 1) {
                        iArr[0] = 100002;
                    }
                    Intrinsics.checkNotNull(xe7VarJ);
                    k(dBFamilyMemberInfoB, dBUserInfoQuery, xe7VarJ, "update");
                } else {
                    wm4.c("UserHelper", "insertUserInfo: insertList");
                    userInfoDao.b(dBUserInfoC);
                    qq9.c cVarI3 = q42Var.i();
                    qq9.c cVarI4 = q42Var.i();
                    String ssoid2 = dBUserInfoC.getSsoid();
                    Intrinsics.checkNotNullExpressionValue(ssoid2, "getSsoid(...)");
                    cVarI3.r(cVarI4.e(ssoid2) + q42Var.i().I(), dBUserInfoC.getGuideStatus());
                    cgl.H(mContext, dBUserInfoC.getSsoid());
                    Intrinsics.checkNotNull(xe7VarJ);
                    k(dBFamilyMemberInfoB, dBUserInfoC, xe7VarJ, "insert");
                }
                if (z) {
                    Object objNavigation = u1.c().a("/health/HealthConnectDataManager").navigation();
                    Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.base.router.health.IHCDataShareService");
                    ((IHCDataShareService) objNavigation).insertData(1040, dBUserInfoC.getModifiedTime(), dBUserInfoC.getModifiedTime());
                }
                if (z2) {
                    Object objNavigation2 = u1.c().a("/health/HealthConnectDataManager").navigation();
                    Intrinsics.checkNotNull(objNavigation2, "null cannot be cast to non-null type com.heytap.health.base.router.health.IHCDataShareService");
                    ((IHCDataShareService) objNavigation2).insertData(1021, dBUserInfoC.getModifiedTime(), dBUserInfoC.getModifiedTime());
                }
                if (iArr[0] == 0) {
                    z12.y(mContext);
                }
                hy4.a.f(3, 0);
                xwa.b(listener, iArr[0], mBlanketDataReturn);
                return;
            }
            wm4.d("UserHelper", "insertUserInfo() param is null!");
            xwa.b(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
        } catch (Exception e) {
            wm4.b("UserHelper", "insert user info e = " + e.getMessage());
            xwa.b(listener, 101001, mBlanketDataReturn);
        }
    }

    public final void g(UserInfo userInfo) {
        String sex = userInfo != null ? userInfo.getSex() : null;
        if (sex != null && sex.length() != 0 && !Intrinsics.areEqual(UserInfo.SEX_FEMALE, userInfo.getSex()) && !Intrinsics.areEqual(UserInfo.SEX_OTHER, userInfo.getSex())) {
            userInfo.setSex("M");
        }
        String birthday = userInfo != null ? userInfo.getBirthday() : null;
        if (birthday != null && birthday.length() != 0) {
            String birthday2 = userInfo.getBirthday();
            if (!cgl.v(birthday2 != null ? StringsKt.replace$default(birthday2, "-", "", false, 4, (Object) null) : null)) {
                userInfo.setBirthday(UserInfo.BIRTHDAY_DEFAULT);
            }
        }
        String height = userInfo != null ? userInfo.getHeight() : null;
        if ((height == null || height.length() == 0 || !cgl.v(userInfo.getHeight())) && userInfo != null) {
            userInfo.setHeight(UserInfo.HEIGHT_DEFAULT);
        }
        String weight = userInfo != null ? userInfo.getWeight() : null;
        if ((weight == null || weight.length() == 0 || !cgl.v(userInfo.getWeight())) && userInfo != null) {
            userInfo.setWeight("60000");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(UserInfo userInfo) {
        String sex = userInfo != null ? userInfo.getSex() : null;
        if ((sex == null || sex.length() == 0 || (!Intrinsics.areEqual(UserInfo.SEX_FEMALE, userInfo.getSex()) && !Intrinsics.areEqual(UserInfo.SEX_OTHER, userInfo.getSex()))) && userInfo != null) {
            userInfo.setSex("M");
        }
        String birthday = userInfo != null ? userInfo.getBirthday() : null;
        if (birthday != null && birthday.length() != 0) {
            String birthday2 = userInfo.getBirthday();
            if (!cgl.v(birthday2 != null ? StringsKt.replace$default(birthday2, "-", "", false, 4, (Object) null) : null)) {
            }
        } else if (userInfo != null) {
            userInfo.setBirthday(UserInfo.BIRTHDAY_DEFAULT);
        }
        String height = userInfo != null ? userInfo.getHeight() : null;
        if ((height == null || height.length() == 0 || !cgl.v(userInfo.getHeight()) || Intrinsics.areEqual("0", userInfo.getHeight())) && userInfo != null) {
            userInfo.setHeight(UserInfo.HEIGHT_DEFAULT);
        }
        String weight = userInfo != null ? userInfo.getWeight() : null;
        if ((weight == null || weight.length() == 0 || !cgl.v(userInfo.getWeight()) || Intrinsics.areEqual("0", userInfo.getWeight())) && userInfo != null) {
            userInfo.setWeight("60000");
        }
    }

    public final void i(@Nullable String ssoid, int goalType, @Nullable ICommonListener listener, @NotNull g6o userGoalInfoDao) {
        Intrinsics.checkNotNullParameter(userGoalInfoDao, "userGoalInfoDao");
        try {
            if (ssoid == null) {
                xwa.a(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
                return;
            }
            ArrayList arrayList = new ArrayList();
            DBUserGoalInfo dBUserGoalInfoE = userGoalInfoDao.e(ssoid, goalType);
            wm4.c("UserHelper", "readUserGoalInfo: " + dBUserGoalInfoE + ", goal type is " + goalType);
            zx4.f(dBUserGoalInfoE, 2);
            UserGoalInfo userGoalInfoH = rw4.a.h(dBUserGoalInfoE);
            wm4.a("UserHelper", "readUserGoalInfo: " + userGoalInfoH + ", goal type is " + goalType);
            if (userGoalInfoH != null) {
                arrayList.add(userGoalInfoH);
            } else {
                wm4.d("UserHelper", "readUserGoalInfo from db is null, return default goal!");
                arrayList.add(l(ssoid, goalType));
            }
            xwa.d(listener, 0, arrayList);
        } catch (Exception e) {
            wm4.b("UserHelper", "read user goal info e = " + e.getMessage());
            xwa.a(listener, 101002, mBlanketDataReturn);
        }
    }

    public final void j(@Nullable String ssoid, @Nullable ICommonListener listener, @NotNull u6o userInfoDao) {
        Intrinsics.checkNotNullParameter(userInfoDao, "userInfoDao");
        try {
            if (ssoid == null) {
                wm4.d("UserHelper", "readUserInfo() ssoid is null!");
                xwa.a(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
                return;
            }
            wm4.c("UserHelper", "readUserInfo id:" + ssoid);
            ArrayList arrayList = new ArrayList();
            DBUserInfo dBUserInfoQuery = userInfoDao.query(ssoid);
            wm4.c("UserHelper", "readUserInfo: dbUserInfo is " + dBUserInfoQuery);
            zx4.g(dBUserInfoQuery, 2);
            UserInfo userInfoI = rw4.a.i(dBUserInfoQuery);
            wm4.a("UserHelper", "readUserInfo: " + userInfoI);
            if (userInfoI == null) {
                xwa.a(listener, 101002, arrayList);
                return;
            }
            h(userInfoI);
            arrayList.add(userInfoI);
            xwa.d(listener, 0, arrayList);
        } catch (Exception e) {
            wm4.b("UserHelper", "read user info e = " + e.getMessage());
            xwa.a(listener, 101002, mBlanketDataReturn);
        }
    }

    public final void k(DBFamilyMemberInfo dbFamilyMemberInfo, DBUserInfo dbUserInfo, xe7 familyMemberInfoDao, String actionMsg) {
        if (dbFamilyMemberInfo == null) {
            dbFamilyMemberInfo = new DBFamilyMemberInfo();
        }
        zx4.g(dbUserInfo, 2);
        dbFamilyMemberInfo.setSsoid(dbUserInfo.getSsoid());
        dbFamilyMemberInfo.setSex(dbUserInfo.getSex());
        String userName = dbUserInfo.getUserName();
        if (userName != null && userName.length() != 0) {
            dbFamilyMemberInfo.setUserName(dbUserInfo.getUserName());
        }
        dbFamilyMemberInfo.setUserTagId(dbUserInfo.getSsoid());
        String avatar = dbUserInfo.getAvatar();
        if (avatar != null && avatar.length() != 0) {
            dbFamilyMemberInfo.setAvatar(dbUserInfo.getAvatar());
        }
        dbFamilyMemberInfo.setBirthday(dbUserInfo.getBirthday());
        dbFamilyMemberInfo.setHeight(dbUserInfo.getHeight());
        dbFamilyMemberInfo.setCreateTimestamp(dbUserInfo.getCreateTime());
        dbFamilyMemberInfo.setSubAccount(0);
        wm4.a("UserHelper", "insertUserInfo " + actionMsg + " dbFamilyMemberInfo: " + dbFamilyMemberInfo + ", ssoid = " + dbUserInfo.getSsoid());
        familyMemberInfoDao.c(dbFamilyMemberInfo);
    }

    public final UserGoalInfo l(String ssoid, int goalType) {
        UserGoalInfo userGoalInfo = new UserGoalInfo();
        userGoalInfo.setSsoid(ssoid);
        userGoalInfo.setType(goalType);
        boolean zE = q42.a.f().e();
        wm4.c("UserHelper", "support new goal:" + zE);
        switch (goalType) {
            case 0:
                if (!zE) {
                    userGoalInfo.setValue(UserGoalInfo.STEPS_GOAL_DEFAULT);
                    break;
                } else {
                    userGoalInfo.setValue(UserGoalInfo.DEVICE_STEPS_GOAL_DEFAULT);
                    break;
                }
            case 1:
                userGoalInfo.setValue("60000");
                break;
            case 2:
            case 4:
                userGoalInfo.setValue(UserGoalInfo.TRACK_SPORT_GOAL_DEFAULT_RUN);
                break;
            case 3:
                userGoalInfo.setValue(UserGoalInfo.TRACK_SPORT_GOAL_DEFAULT);
                break;
            case 5:
                if (!zE) {
                    userGoalInfo.setValue(UserGoalInfo.CONSUMPTION_GOAL_DEFAULT);
                    break;
                } else {
                    userGoalInfo.setValue(UserGoalInfo.DEVICE_CONSUMPTION_GOAL_DEFAULT);
                    break;
                }
            case 9:
                if (!zE) {
                    userGoalInfo.setValue(UserGoalInfo.WORKOUT_GOAL_DEFAULT);
                    break;
                } else {
                    userGoalInfo.setValue("10");
                    break;
                }
            case 10:
                if (!zE) {
                    userGoalInfo.setValue(UserGoalInfo.MOVE_ABOUT_TIMES_GOAL_DEFAULT);
                    break;
                } else {
                    userGoalInfo.setValue("10");
                    break;
                }
            case 11:
                userGoalInfo.setValue(UserGoalInfo.TRACK_SPORT_GOAL_DEFAULT_RIDE);
                break;
        }
        return userGoalInfo;
    }

    public final void m(@Nullable UserPreference userPreference, boolean needNotifyChange, @Nullable IDataOperateListener listener, @NotNull s7o userPreferenceDao, @NotNull Context mContext) {
        DBUserPreference dBUserPreferenceF;
        Intrinsics.checkNotNullParameter(userPreferenceDao, "userPreferenceDao");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        try {
            if (userPreference == null) {
                wm4.d("UserHelper", "setUserPreference() param is null!");
                xwa.b(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, mBlanketDataReturn);
                return;
            }
            DBUserPreference dBUserPreferenceD = rw4.a.d(userPreference);
            if (dBUserPreferenceD == null) {
                return;
            }
            wm4.c("UserHelper", "setUserPreference: key:" + userPreference.getKey());
            int iL = 0;
            if (s8o.f(dBUserPreferenceD.getSsoid()) || s8o.k(dBUserPreferenceD.getKey())) {
                dBUserPreferenceF = userPreferenceDao.f(dBUserPreferenceD.getSsoid(), dBUserPreferenceD.getKey());
            } else {
                String ssoid = dBUserPreferenceD.getSsoid();
                String key = dBUserPreferenceD.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
                dBUserPreferenceF = userPreferenceDao.f(ssoid, ((String[]) new Regex("/").split(key, 0).toArray(new String[0]))[1]);
            }
            if (dBUserPreferenceF != null) {
                wm4.c("UserHelper", "setUserPreference: update");
                iL = s8o.m(userPreference, dBUserPreferenceD, 0, dBUserPreferenceF, userPreferenceDao);
            } else {
                wm4.c("UserHelper", "setUserPreference: insert:");
                if (!s8o.f(dBUserPreferenceD.getSsoid()) && (!s8o.k(dBUserPreferenceD.getKey()) || userPreference.getPushToCloud())) {
                    iL = s8o.l(dBUserPreferenceD, null, userPreference, userPreferenceDao);
                } else if (userPreferenceDao.d(dBUserPreferenceD).longValue() <= 0) {
                    iL = 101001;
                }
            }
            if (iL == 0 && (Intrinsics.areEqual(userPreference.getKey(), "USER_REST") || Intrinsics.areEqual(userPreference.getKey(), "USER_REST_NEW"))) {
                q42 q42Var = q42.a;
                q42Var.h().c(q42Var.b().c());
            }
            if (iL == 0 && needNotifyChange) {
                z12.z(mContext, userPreference.getKey());
            }
            if (iL == 0 && Intrinsics.areEqual(userPreference.getKey(), "NAP_SUNSHINEDURATION")) {
                try {
                    p(mContext, userPreference.getSsoid(), userPreference.getValue());
                } catch (Exception e) {
                    wm4.b("UserHelper", "updateSunshineStatTargetDuration error: " + e.getMessage());
                }
            }
            xwa.b(listener, iL, mBlanketDataReturn);
        } catch (Exception e2) {
            wm4.b("UserHelper", "setUserPreference e = " + e2.getMessage());
            xwa.b(listener, 101001, mBlanketDataReturn);
        }
    }

    public final int n(DBUserInfo userInfo1, DBUserInfo dbUserInfo, u6o userInfoDao) {
        userInfo1.setHeight(dbUserInfo.getHeight());
        userInfo1.setWeight(dbUserInfo.getWeight());
        userInfo1.setModifiedTime(dbUserInfo.getModifiedTime());
        int iA = userInfoDao.a(userInfo1);
        q42 q42Var = q42.a;
        qq9.c cVarI = q42Var.i();
        qq9.c cVarI2 = q42Var.i();
        String ssoid = userInfo1.getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        cVarI.r(cVarI2.e(ssoid) + q42Var.i().I(), userInfo1.getGuideStatus());
        return iA;
    }

    public final int o(DBUserInfo userInfo1, DBUserInfo dbUserInfo, u6o userInfoDao) {
        userInfo1.setHeight(dbUserInfo.getHeight());
        userInfo1.setWeight(dbUserInfo.getWeight());
        userInfo1.setSex(dbUserInfo.getSex());
        userInfo1.setBirthday(dbUserInfo.getBirthday());
        userInfo1.setBloodPressureType(dbUserInfo.getBloodPressureType());
        userInfo1.setModifiedTime(dbUserInfo.getModifiedTime());
        return userInfoDao.a(userInfo1);
    }

    public final void p(Context context, String ssoid, String targetDurationValue) {
        if (ssoid == null || ssoid.length() == 0 || targetDurationValue == null || targetDurationValue.length() == 0) {
            wm4.d("UserHelper", "updateSunshineStatTargetDuration: ssoid or targetDurationValue is empty");
            return;
        }
        try {
            Integer intOrNull = StringsKt.toIntOrNull(targetDurationValue);
            if (intOrNull == null) {
                wm4.d("UserHelper", "updateSunshineStatTargetDuration: invalid targetDurationValue: " + targetDurationValue);
                return;
            }
            int i = h55.i(System.currentTimeMillis());
            List<DBSunshineStat> listE = AppDatabase.M(context).X0().e(ssoid, i);
            if (listE.isEmpty()) {
                wm4.a("UserHelper", "updateSunshineStatTargetDuration: no data found for date " + i + ", skip update");
                return;
            }
            wm4.c("UserHelper", "updateSunshineStatTargetDuration: found " + listE.size() + " records for date " + i);
            Iterator<DBSunshineStat> it = listE.iterator();
            while (it.hasNext()) {
                it.next().setTargetDuration(intOrNull.intValue());
            }
            uck.b(1081).a(new ArrayList(listE), false);
            wm4.c("UserHelper", "updateSunshineStatTargetDuration: targetDuration=" + intOrNull);
        } catch (Exception e) {
            wm4.b("UserHelper", "updateSunshineStatTargetDuration exception: " + e.getMessage());
        }
    }
}
