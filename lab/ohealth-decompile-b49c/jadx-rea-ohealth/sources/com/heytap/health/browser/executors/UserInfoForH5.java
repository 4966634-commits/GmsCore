package com.heytap.health.browser.executors;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.account.AccountUserInfo;
import com.heytap.health.base.router.UserInfoService;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.browser.executors.UserInfoForH5;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.v2b;
import java.util.HashMap;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0011\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/browser/executors/UserInfoForH5;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Lcom/google/gson/JsonElement;", "", "handleResult", "e", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "tag", "Lcom/heytap/health/browser/executors/UserInfoForH5$UserInfo;", "b", "Lcom/heytap/health/browser/executors/UserInfoForH5$UserInfo;", "getUserInfo", "()Lcom/heytap/health/browser/executors/UserInfoForH5$UserInfo;", "setUserInfo", "(Lcom/heytap/health/browser/executors/UserInfoForH5$UserInfo;)V", "userInfo", "UserInfo", "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class UserInfoForH5 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String tag = "UserInfoForH5";

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public UserInfo userInfo = new UserInfo("", "", "", "", "", "");

    @Keep
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006&"}, d2 = {"Lcom/heytap/health/browser/executors/UserInfoForH5$UserInfo;", "", "userName", "", DBTableConstants.DBFamilyMemberInfoTable.AVATAR, "gender", "weight", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "age", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUserName", "()Ljava/lang/String;", "setUserName", "(Ljava/lang/String;)V", "getAvatar", "setAvatar", "getGender", "setGender", "getWeight", "setWeight", "getHeight", "setHeight", "getAge", "setAge", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "Health-5.1.14_87dd492_261127_overseasOPlusRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class UserInfo {

        @Nullable
        private String age;

        @Nullable
        private String avatar;

        @Nullable
        private String gender;

        @Nullable
        private String height;

        @Nullable
        private String userName;

        @Nullable
        private String weight;

        public UserInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
            this.userName = str;
            this.avatar = str2;
            this.gender = str3;
            this.weight = str4;
            this.height = str5;
            this.age = str6;
        }

        public static /* synthetic */ UserInfo copy$default(UserInfo userInfo, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                str = userInfo.userName;
            }
            if ((i & 2) != 0) {
                str2 = userInfo.avatar;
            }
            if ((i & 4) != 0) {
                str3 = userInfo.gender;
            }
            if ((i & 8) != 0) {
                str4 = userInfo.weight;
            }
            if ((i & 16) != 0) {
                str5 = userInfo.height;
            }
            if ((i & 32) != 0) {
                str6 = userInfo.age;
            }
            String str7 = str5;
            String str8 = str6;
            return userInfo.copy(str, str2, str3, str4, str7, str8);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final String getUserName() {
            return this.userName;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final String getAvatar() {
            return this.avatar;
        }

        @Nullable
        /* renamed from: component3, reason: from getter */
        public final String getGender() {
            return this.gender;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final String getWeight() {
            return this.weight;
        }

        @Nullable
        /* renamed from: component5, reason: from getter */
        public final String getHeight() {
            return this.height;
        }

        @Nullable
        /* renamed from: component6, reason: from getter */
        public final String getAge() {
            return this.age;
        }

        @NotNull
        public final UserInfo copy(@Nullable String userName, @Nullable String avatar, @Nullable String gender, @Nullable String weight, @Nullable String height, @Nullable String age) {
            return new UserInfo(userName, avatar, gender, weight, height, age);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserInfo)) {
                return false;
            }
            UserInfo userInfo = (UserInfo) other;
            return Intrinsics.areEqual(this.userName, userInfo.userName) && Intrinsics.areEqual(this.avatar, userInfo.avatar) && Intrinsics.areEqual(this.gender, userInfo.gender) && Intrinsics.areEqual(this.weight, userInfo.weight) && Intrinsics.areEqual(this.height, userInfo.height) && Intrinsics.areEqual(this.age, userInfo.age);
        }

        @Nullable
        public final String getAge() {
            return this.age;
        }

        @Nullable
        public final String getAvatar() {
            return this.avatar;
        }

        @Nullable
        public final String getGender() {
            return this.gender;
        }

        @Nullable
        public final String getHeight() {
            return this.height;
        }

        @Nullable
        public final String getUserName() {
            return this.userName;
        }

        @Nullable
        public final String getWeight() {
            return this.weight;
        }

        public int hashCode() {
            String str = this.userName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.avatar;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.gender;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.weight;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.height;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.age;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        public final void setAge(@Nullable String str) {
            this.age = str;
        }

        public final void setAvatar(@Nullable String str) {
            this.avatar = str;
        }

        public final void setGender(@Nullable String str) {
            this.gender = str;
        }

        public final void setHeight(@Nullable String str) {
            this.height = str;
        }

        public final void setUserName(@Nullable String str) {
            this.userName = str;
        }

        public final void setWeight(@Nullable String str) {
            this.weight = str;
        }

        @NotNull
        public String toString() {
            return "UserInfo(userName=" + this.userName + ", avatar=" + this.avatar + ", gender=" + this.gender + ", weight=" + this.weight + ", height=" + this.height + ", age=" + this.age + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, androidx.lifecycle.MediatorLiveData] */
    public static final void f(final Context context, final UserInfoForH5 userInfoForH5, final Function1 function1) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? mediatorLiveData = new MediatorLiveData();
        UserInfo userInfo = userInfoForH5.userInfo;
        objectRef.element = mediatorLiveData;
        Object objG = u1.c().g(UserInfoService.class);
        Intrinsics.checkNotNull(objG, "null cannot be cast to non-null type com.heytap.health.base.router.UserInfoService");
        ((MediatorLiveData) objectRef.element).addSource(((UserInfoService) objG).p3(context), new a(new Function1() { // from class: com.oplus.aiunit.vision.a7o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserInfoForH5.g(objectRef, userInfoForH5, (HashMap) obj);
            }
        }));
        ((MediatorLiveData) objectRef.element).addSource(bm.a().m(), new a(new Function1() { // from class: com.oplus.aiunit.vision.b7o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserInfoForH5.h(objectRef, userInfoForH5, (AccountUserInfo) obj);
            }
        }));
        MediatorLiveData mediatorLiveData2 = (MediatorLiveData) objectRef.element;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mediatorLiveData2.observe((LifecycleOwner) context, new Observer() { // from class: com.oplus.aiunit.vision.c7o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UserInfoForH5.i(this.i, context, function1, (UserInfoForH5.UserInfo) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit g(Ref.ObjectRef objectRef, UserInfoForH5 userInfoForH5, HashMap map) {
        UserInfo userInfo;
        String str;
        String str2;
        UserInfo userInfo2 = (UserInfo) ((MediatorLiveData) objectRef.element).getValue();
        String strValueOf = String.valueOf(map.get("gender"));
        String strValueOf2 = String.valueOf(map.get(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT));
        String strValueOf3 = String.valueOf(map.get("age"));
        String strValueOf4 = String.valueOf(map.get("weight"));
        MediatorLiveData mediatorLiveData = (MediatorLiveData) objectRef.element;
        if (userInfo2 == null) {
            str = strValueOf;
            str2 = strValueOf3;
            userInfo = new UserInfo("", "", str, strValueOf4, strValueOf2, str2);
        } else {
            userInfo = UserInfo.copy$default(userInfo2, null, null, strValueOf.length() == 0 ? userInfo2.getGender() : strValueOf, strValueOf4.length() == 0 ? userInfo2.getWeight() : strValueOf4, strValueOf2.length() == 0 ? userInfo2.getHeight() : strValueOf2, strValueOf3.length() == 0 ? userInfo2.getAge() : strValueOf3, 3, null);
            if (userInfo != null) {
                str = strValueOf;
                str2 = strValueOf3;
            }
        }
        mediatorLiveData.setValue(userInfo);
        v2b.e(userInfoForH5.tag, "userInfoFromLocal change:" + userInfo2 + Consistents.SPLIT_DOS + str2 + Consistents.SPLIT_DOS + str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit h(Ref.ObjectRef objectRef, UserInfoForH5 userInfoForH5, AccountUserInfo accountUserInfo) {
        UserInfo userInfo;
        if (accountUserInfo != null) {
            UserInfo userInfo2 = (UserInfo) ((MediatorLiveData) objectRef.element).getValue();
            MediatorLiveData mediatorLiveData = (MediatorLiveData) objectRef.element;
            if (userInfo2 == null) {
                userInfo = new UserInfo(accountUserInfo.userName, accountUserInfo.avatarUrl, accountUserInfo.gender, "", "", "");
                mediatorLiveData.setValue(userInfo);
            } else {
                String str = accountUserInfo.userName;
                String userName = (str == null || str.length() == 0) ? userInfo2.getUserName() : accountUserInfo.userName;
                String str2 = accountUserInfo.avatarUrl;
                userInfo = UserInfo.copy$default(userInfo2, userName, (str2 == null || str2.length() == 0) ? userInfo2.getAvatar() : accountUserInfo.avatarUrl, null, null, null, null, 60, null);
                if (userInfo == null) {
                }
                mediatorLiveData.setValue(userInfo);
            }
        }
        v2b.e(userInfoForH5.tag, "userInfoFromAccount change:" + accountUserInfo);
        return Unit.INSTANCE;
    }

    public static final void i(UserInfoForH5 userInfoForH5, Context context, Function1 function1, UserInfo userInfo) {
        f2b.o(userInfoForH5.tag, "final userInfoLiveData change:" + context);
        v2b.e(userInfoForH5.tag, "final send info:" + userInfo);
        if (Intrinsics.areEqual(userInfoForH5.userInfo, userInfo)) {
            return;
        }
        JsonElement jsonTree = new Gson().toJsonTree(userInfo);
        Intrinsics.checkNotNullExpressionValue(jsonTree, "toJsonTree(...)");
        function1.invoke(jsonTree);
        userInfoForH5.userInfo = UserInfo.copy$default(userInfo, null, null, null, null, null, null, 63, null);
    }

    public final void e(@NotNull final Context context, @NotNull final Function1<? super JsonElement, Unit> handleResult) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handleResult, "handleResult");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.z6o
            @Override // java.lang.Runnable
            public final void run() {
                UserInfoForH5.f(context, this, handleResult);
            }
        });
    }
}
