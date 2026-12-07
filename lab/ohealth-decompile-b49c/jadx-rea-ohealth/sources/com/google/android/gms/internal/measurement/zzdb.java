package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.oplus.aiunit.vision.ywq;
import java.util.HashMap;

/* loaded from: classes3.dex */
public abstract class zzdb extends zzbx implements zzdc {
    public zzdb() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static zzdc asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof zzdc ? (zzdc) iInterfaceQueryLocalInterface : new zzde(iBinder);
    }

    @Override // com.google.android.gms.internal.measurement.zzbx
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        zzdd zzdfVar = null;
        zzdd zzdfVar2 = null;
        zzdd zzdfVar3 = null;
        zzdd zzdfVar4 = null;
        zzdi zzdkVar = null;
        zzdi zzdkVar2 = null;
        zzdi zzdkVar3 = null;
        zzdd zzdfVar5 = null;
        zzdd zzdfVar6 = null;
        zzdd zzdfVar7 = null;
        zzdd zzdfVar8 = null;
        zzdd zzdfVar9 = null;
        zzdd zzdfVar10 = null;
        zzdj zzdmVar = null;
        zzdd zzdfVar11 = null;
        zzdd zzdfVar12 = null;
        zzdd zzdfVar13 = null;
        zzdd zzdfVar14 = null;
        zzdd zzdfVar15 = null;
        switch (i) {
            case 1:
                IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzdl zzdlVar = (zzdl) ywq.a(parcel, zzdl.CREATOR);
                long j = parcel.readLong();
                ywq.f(parcel);
                initialize(iObjectWrapperAsInterface, zzdlVar, j);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) ywq.a(parcel, Bundle.CREATOR);
                boolean zH = ywq.h(parcel);
                boolean zH2 = ywq.h(parcel);
                long j2 = parcel.readLong();
                ywq.f(parcel);
                logEvent(string, string2, bundle, zH, zH2, j2);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) ywq.a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdfVar = iInterfaceQueryLocalInterface instanceof zzdd ? (zzdd) iInterfaceQueryLocalInterface : new zzdf(strongBinder);
                }
                long j3 = parcel.readLong();
                ywq.f(parcel);
                logEventAndBundle(string3, string4, bundle2, zzdfVar, j3);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                IObjectWrapper iObjectWrapperAsInterface2 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                boolean zH3 = ywq.h(parcel);
                long j4 = parcel.readLong();
                ywq.f(parcel);
                setUserProperty(string5, string6, iObjectWrapperAsInterface2, zH3, j4);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zH4 = ywq.h(parcel);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdfVar15 = iInterfaceQueryLocalInterface2 instanceof zzdd ? (zzdd) iInterfaceQueryLocalInterface2 : new zzdf(strongBinder2);
                }
                ywq.f(parcel);
                getUserProperties(string7, string8, zH4, zzdfVar15);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdfVar14 = iInterfaceQueryLocalInterface3 instanceof zzdd ? (zzdd) iInterfaceQueryLocalInterface3 : new zzdf(strongBinder3);
                }
                ywq.f(parcel);
                getMaxUserProperties(string9, zzdfVar14);
                break;
            case 7:
                String string10 = parcel.readString();
                long j5 = parcel.readLong();
                ywq.f(parcel);
                setUserId(string10, j5);
                break;
            case 8:
                Bundle bundle3 = (Bundle) ywq.a(parcel, Bundle.CREATOR);
                long j6 = parcel.readLong();
                ywq.f(parcel);
                setConditionalUserProperty(bundle3, j6);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) ywq.a(parcel, Bundle.CREATOR);
                ywq.f(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdfVar13 = iInterfaceQueryLocalInterface4 instanceof zzdd ? (zzdd) iInterfaceQueryLocalInterface4 : new zzdf(strongBinder4);
                }
                ywq.f(parcel);
                getConditionalUserProperties(string13, string14, zzdfVar13);
                break;
            case 11:
                boolean zH5 = ywq.h(parcel);
                long j7 = parcel.readLong();
                ywq.f(parcel);
                setMeasurementEnabled(zH5, j7);
                break;
            case 12:
                long j8 = parcel.readLong();
                ywq.f(parcel);
                resetAnalyticsData(j8);
                break;
            case 13:
                long j9 = parcel.readLong();
                ywq.f(parcel);
                setMinimumSessionDuration(j9);
                break;
            case 14:
                long j10 = parcel.readLong();
                ywq.f(parcel);
                setSessionTimeoutDuration(j10);
                break;
            case 15:
                IObjectWrapper iObjectWrapperAsInterface3 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j11 = parcel.readLong();
                ywq.f(parcel);
                setCurrentScreen(iObjectWrapperAsInterface3, string15, string16, j11);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdfVar12 = iInterfaceQueryLocalInterface5 instanceof zzdd ? (zzdd) iInterfaceQueryLocalInterface5 : new zzdf(strongBinder5);
                }
                ywq.f(parcel);
                getCurrentScreenName(zzdfVar12);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdfVar11 = iInterfaceQueryLocalInterface6 instanceof zzdd ? (zzdd) iInterfaceQueryLocalInterface6 : new zzdf(strongBinder6);
                }
                ywq.f(parcel);
                getCurrentScreenClass(zzdfVar11);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    zzdmVar = iInterfaceQueryLocalInterface7 instanceof zzdj ? (zzdj) iInterfaceQueryLocalInterface7 : new zzdm(strongBinder7);
                }
                ywq.f(parcel);
                setInstanceIdProvider(zzdmVar);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdfVar10 = iInterfaceQueryLocalInterface8 instanceof zzdd ? (zzdd) iInterfaceQueryLocalInterface8 : new zzdf(strongBinder8);
                }
                ywq.f(parcel);
                getCachedAppInstanceId(zzdfVar10);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdfVar9 = iInterfaceQueryLocalInterface9 instanceof zzdd ? (zzdd) iInterfaceQueryLocalInterface9 : new zzdf(strongBinder9);
                }
                ywq.f(parcel);
                getAppInstanceId(zzdfVar9);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdfVar8 = iInterfaceQueryLocalInterface10 instanceof zzdd ? (zzdd) iInterfaceQueryLocalInterface10 : new zzdf(strongBinder10);
                }
                ywq.f(parcel);
                getGmpAppId(zzdfVar8);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdfVar7 = iInterfaceQueryLocalInterface11 instanceof zzdd ? (zzdd) iInterfaceQueryLocalInterface11 : new zzdf(strongBinder11);
                }
                ywq.f(parcel);
                generateEventId(zzdfVar7);
                break;
            case 23:
                String string17 = parcel.readString();
                long j12 = parcel.readLong();
                ywq.f(parcel);
                beginAdUnitExposure(string17, j12);
                break;
            case 24:
                String string18 = parcel.readString();
                long j13 = parcel.readLong();
                ywq.f(parcel);
                endAdUnitExposure(string18, j13);
                break;
            case 25:
                IObjectWrapper iObjectWrapperAsInterface4 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                long j14 = parcel.readLong();
                ywq.f(parcel);
                onActivityStarted(iObjectWrapperAsInterface4, j14);
                break;
            case 26:
                IObjectWrapper iObjectWrapperAsInterface5 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                long j15 = parcel.readLong();
                ywq.f(parcel);
                onActivityStopped(iObjectWrapperAsInterface5, j15);
                break;
            case 27:
                IObjectWrapper iObjectWrapperAsInterface6 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) ywq.a(parcel, Bundle.CREATOR);
                long j16 = parcel.readLong();
                ywq.f(parcel);
                onActivityCreated(iObjectWrapperAsInterface6, bundle5, j16);
                break;
            case 28:
                IObjectWrapper iObjectWrapperAsInterface7 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                long j17 = parcel.readLong();
                ywq.f(parcel);
                onActivityDestroyed(iObjectWrapperAsInterface7, j17);
                break;
            case 29:
                IObjectWrapper iObjectWrapperAsInterface8 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                long j18 = parcel.readLong();
                ywq.f(parcel);
                onActivityPaused(iObjectWrapperAsInterface8, j18);
                break;
            case 30:
                IObjectWrapper iObjectWrapperAsInterface9 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                long j19 = parcel.readLong();
                ywq.f(parcel);
                onActivityResumed(iObjectWrapperAsInterface9, j19);
                break;
            case 31:
                IObjectWrapper iObjectWrapperAsInterface10 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdfVar6 = iInterfaceQueryLocalInterface12 instanceof zzdd ? (zzdd) iInterfaceQueryLocalInterface12 : new zzdf(strongBinder12);
                }
                long j20 = parcel.readLong();
                ywq.f(parcel);
                onActivitySaveInstanceState(iObjectWrapperAsInterface10, zzdfVar6, j20);
                break;
            case 32:
                Bundle bundle6 = (Bundle) ywq.a(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdfVar5 = iInterfaceQueryLocalInterface13 instanceof zzdd ? (zzdd) iInterfaceQueryLocalInterface13 : new zzdf(strongBinder13);
                }
                long j21 = parcel.readLong();
                ywq.f(parcel);
                performAction(bundle6, zzdfVar5, j21);
                break;
            case 33:
                int i3 = parcel.readInt();
                String string19 = parcel.readString();
                IObjectWrapper iObjectWrapperAsInterface11 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                IObjectWrapper iObjectWrapperAsInterface12 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                IObjectWrapper iObjectWrapperAsInterface13 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                ywq.f(parcel);
                logHealthData(i3, string19, iObjectWrapperAsInterface11, iObjectWrapperAsInterface12, iObjectWrapperAsInterface13);
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    zzdkVar3 = iInterfaceQueryLocalInterface14 instanceof zzdi ? (zzdi) iInterfaceQueryLocalInterface14 : new zzdk(strongBinder14);
                }
                ywq.f(parcel);
                setEventInterceptor(zzdkVar3);
                break;
            case 35:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    zzdkVar2 = iInterfaceQueryLocalInterface15 instanceof zzdi ? (zzdi) iInterfaceQueryLocalInterface15 : new zzdk(strongBinder15);
                }
                ywq.f(parcel);
                registerOnMeasurementEventListener(zzdkVar2);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    zzdkVar = iInterfaceQueryLocalInterface16 instanceof zzdi ? (zzdi) iInterfaceQueryLocalInterface16 : new zzdk(strongBinder16);
                }
                ywq.f(parcel);
                unregisterOnMeasurementEventListener(zzdkVar);
                break;
            case 37:
                HashMap mapB = ywq.b(parcel);
                ywq.f(parcel);
                initForTests(mapB);
                break;
            case 38:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdfVar4 = iInterfaceQueryLocalInterface17 instanceof zzdd ? (zzdd) iInterfaceQueryLocalInterface17 : new zzdf(strongBinder17);
                }
                int i4 = parcel.readInt();
                ywq.f(parcel);
                getTestFlag(zzdfVar4, i4);
                break;
            case 39:
                boolean zH6 = ywq.h(parcel);
                ywq.f(parcel);
                setDataCollectionEnabled(zH6);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdfVar3 = iInterfaceQueryLocalInterface18 instanceof zzdd ? (zzdd) iInterfaceQueryLocalInterface18 : new zzdf(strongBinder18);
                }
                ywq.f(parcel);
                isDataCollectionEnabled(zzdfVar3);
                break;
            case 41:
            case 47:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) ywq.a(parcel, Bundle.CREATOR);
                ywq.f(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long j22 = parcel.readLong();
                ywq.f(parcel);
                clearMeasurementEnabled(j22);
                break;
            case 44:
                Bundle bundle8 = (Bundle) ywq.a(parcel, Bundle.CREATOR);
                long j23 = parcel.readLong();
                ywq.f(parcel);
                setConsent(bundle8, j23);
                break;
            case 45:
                Bundle bundle9 = (Bundle) ywq.a(parcel, Bundle.CREATOR);
                long j24 = parcel.readLong();
                ywq.f(parcel);
                setConsentThirdParty(bundle9, j24);
                break;
            case 46:
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    zzdfVar2 = iInterfaceQueryLocalInterface19 instanceof zzdd ? (zzdd) iInterfaceQueryLocalInterface19 : new zzdf(strongBinder19);
                }
                ywq.f(parcel);
                getSessionId(zzdfVar2);
                break;
            case 48:
                Intent intent = (Intent) ywq.a(parcel, Intent.CREATOR);
                ywq.f(parcel);
                setSgtmDebugInfo(intent);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
