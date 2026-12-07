package com.oplus.aiunit.vision;

import java.io.IOException;

/* loaded from: classes4.dex */
public final class xw0 implements ts3 {
    public static final ts3 a = new xw0();

    public static final class a implements dcd<AndroidApplicationInfo> {
        public static final a a = new a();
        public static final hl7 b = hl7.d("packageName");
        public static final hl7 c = hl7.d("versionName");
        public static final hl7 d = hl7.d("appBuildVersion");
        public static final hl7 e = hl7.d("deviceManufacturer");
        public static final hl7 f = hl7.d("currentProcessDetails");
        public static final hl7 g = hl7.d("appProcessDetails");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(AndroidApplicationInfo androidApplicationInfo, ecd ecdVar) throws IOException {
            ecdVar.g(b, androidApplicationInfo.getPackageName());
            ecdVar.g(c, androidApplicationInfo.getVersionName());
            ecdVar.g(d, androidApplicationInfo.getAppBuildVersion());
            ecdVar.g(e, androidApplicationInfo.getDeviceManufacturer());
            ecdVar.g(f, androidApplicationInfo.getCurrentProcessDetails());
            ecdVar.g(g, androidApplicationInfo.b());
        }
    }

    public static final class b implements dcd<ApplicationInfo> {
        public static final b a = new b();
        public static final hl7 b = hl7.d("appId");
        public static final hl7 c = hl7.d("deviceModel");
        public static final hl7 d = hl7.d("sessionSdkVersion");
        public static final hl7 e = hl7.d("osVersion");
        public static final hl7 f = hl7.d("logEnvironment");
        public static final hl7 g = hl7.d("androidAppInfo");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ApplicationInfo applicationInfo, ecd ecdVar) throws IOException {
            ecdVar.g(b, applicationInfo.getAppId());
            ecdVar.g(c, applicationInfo.getDeviceModel());
            ecdVar.g(d, applicationInfo.getSessionSdkVersion());
            ecdVar.g(e, applicationInfo.getOsVersion());
            ecdVar.g(f, applicationInfo.getLogEnvironment());
            ecdVar.g(g, applicationInfo.getAndroidAppInfo());
        }
    }

    public static final class c implements dcd<DataCollectionStatus> {
        public static final c a = new c();
        public static final hl7 b = hl7.d("performance");
        public static final hl7 c = hl7.d("crashlytics");
        public static final hl7 d = hl7.d("sessionSamplingRate");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(DataCollectionStatus dataCollectionStatus, ecd ecdVar) throws IOException {
            ecdVar.g(b, dataCollectionStatus.getPerformance());
            ecdVar.g(c, dataCollectionStatus.getCrashlytics());
            ecdVar.f(d, dataCollectionStatus.getSessionSamplingRate());
        }
    }

    public static final class d implements dcd<ProcessDetails> {
        public static final d a = new d();
        public static final hl7 b = hl7.d("processName");
        public static final hl7 c = hl7.d("pid");
        public static final hl7 d = hl7.d("importance");
        public static final hl7 e = hl7.d("defaultProcess");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ProcessDetails processDetails, ecd ecdVar) throws IOException {
            ecdVar.g(b, processDetails.getProcessName());
            ecdVar.d(c, processDetails.getPid());
            ecdVar.d(d, processDetails.getImportance());
            ecdVar.e(e, processDetails.getIsDefaultProcess());
        }
    }

    public static final class e implements dcd<SessionEvent> {
        public static final e a = new e();
        public static final hl7 b = hl7.d("eventType");
        public static final hl7 c = hl7.d("sessionData");
        public static final hl7 d = hl7.d("applicationInfo");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(SessionEvent sessionEvent, ecd ecdVar) throws IOException {
            ecdVar.g(b, sessionEvent.getEventType());
            ecdVar.g(c, sessionEvent.getSessionData());
            ecdVar.g(d, sessionEvent.getApplicationInfo());
        }
    }

    public static final class f implements dcd<SessionInfo> {
        public static final f a = new f();
        public static final hl7 b = hl7.d("sessionId");
        public static final hl7 c = hl7.d("firstSessionId");
        public static final hl7 d = hl7.d("sessionIndex");
        public static final hl7 e = hl7.d("eventTimestampUs");
        public static final hl7 f = hl7.d("dataCollectionStatus");
        public static final hl7 g = hl7.d("firebaseInstallationId");
        public static final hl7 h = hl7.d("firebaseAuthenticationToken");

        @Override // com.oplus.aiunit.vision.lw6
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(SessionInfo sessionInfo, ecd ecdVar) throws IOException {
            ecdVar.g(b, sessionInfo.getSessionId());
            ecdVar.g(c, sessionInfo.getFirstSessionId());
            ecdVar.d(d, sessionInfo.getSessionIndex());
            ecdVar.c(e, sessionInfo.getEventTimestampUs());
            ecdVar.g(f, sessionInfo.getDataCollectionStatus());
            ecdVar.g(g, sessionInfo.getFirebaseInstallationId());
            ecdVar.g(h, sessionInfo.getFirebaseAuthenticationToken());
        }
    }

    @Override // com.oplus.aiunit.vision.ts3
    public void a(nw6<?> nw6Var) {
        nw6Var.a(SessionEvent.class, e.a);
        nw6Var.a(SessionInfo.class, f.a);
        nw6Var.a(DataCollectionStatus.class, c.a);
        nw6Var.a(ApplicationInfo.class, b.a);
        nw6Var.a(AndroidApplicationInfo.class, a.a);
        nw6Var.a(ProcessDetails.class, d.a);
    }
}
