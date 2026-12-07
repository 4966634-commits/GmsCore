package com.heytap.sports.cast.watch.ipc;

import android.app.PendingIntent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.heytap.sports.cast.watch.ipc.ICourseWatchOverlayCallback;
import com.heytap.sports.cast.watch.ipc.ISportCastOperationCallback;
import com.heytap.sports.cast.watch.ipc.ISportCastReverseCallback;

/* loaded from: classes7.dex */
public interface ISportCastTransportAidl extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl";

    public static class Default implements ISportCastTransportAidl {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void cancelReverse(String str) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void clearCourseVideoDragBounds(String str) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void confirmCourseProjectionEndContinue(long j) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void confirmCourseProjectionEndWithoutSave(long j) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void dismissCourseProjectionInvalidResult() throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void finishCourseProjection(String str, ISportCastOperationCallback iSportCastOperationCallback) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public boolean isCourseProjectionPaused() throws RemoteException {
            return false;
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public boolean isSportCastSupported(String str) throws RemoteException {
            return false;
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void pauseCourseProjectionFromVideo(String str) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void registerCourseWatchOverlayCallback(ICourseWatchOverlayCallback iCourseWatchOverlayCallback) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void reportForegroundConsentDialogUnavailable(long j) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void reportForegroundConsentResult(long j, int i) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void reportMainAppForeground(boolean z) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void reportPhoneSportStatus(long j, int i, int i2) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void resumeCourseProjectionFromVideo(String str) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void setCoursePageForeground(boolean z) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void setCourseProjectionSurfaceMode(String str, int i) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void setCourseVideoDragBounds(String str, int i, int i2, int i3, int i4) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void showCourseFloatWindow(String str, ISportCastOperationCallback iSportCastOperationCallback) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void showCourseNotification(String str, ISportCastOperationCallback iSportCastOperationCallback) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void showCourseNotificationOnly(String str, ISportCastOperationCallback iSportCastOperationCallback) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void startReverse(String str, String str2, int i, int i2, int i3, int i4, String str3, int i5, boolean z, PendingIntent pendingIntent, ISportCastReverseCallback iSportCastReverseCallback) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void stopCourseProjection(String str, ISportCastOperationCallback iSportCastOperationCallback) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void unregisterCourseWatchOverlayCallback(ICourseWatchOverlayCallback iCourseWatchOverlayCallback) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
        public void upgradeCourseProjectionSurfaceToFloat(String str) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements ISportCastTransportAidl {
        static final int TRANSACTION_cancelReverse = 3;
        static final int TRANSACTION_clearCourseVideoDragBounds = 12;
        static final int TRANSACTION_confirmCourseProjectionEndContinue = 16;
        static final int TRANSACTION_confirmCourseProjectionEndWithoutSave = 17;
        static final int TRANSACTION_dismissCourseProjectionInvalidResult = 18;
        static final int TRANSACTION_finishCourseProjection = 10;
        static final int TRANSACTION_isCourseProjectionPaused = 15;
        static final int TRANSACTION_isSportCastSupported = 1;
        static final int TRANSACTION_pauseCourseProjectionFromVideo = 13;
        static final int TRANSACTION_registerCourseWatchOverlayCallback = 24;
        static final int TRANSACTION_reportForegroundConsentDialogUnavailable = 21;
        static final int TRANSACTION_reportForegroundConsentResult = 20;
        static final int TRANSACTION_reportMainAppForeground = 5;
        static final int TRANSACTION_reportPhoneSportStatus = 4;
        static final int TRANSACTION_resumeCourseProjectionFromVideo = 14;
        static final int TRANSACTION_setCoursePageForeground = 19;
        static final int TRANSACTION_setCourseProjectionSurfaceMode = 22;
        static final int TRANSACTION_setCourseVideoDragBounds = 11;
        static final int TRANSACTION_showCourseFloatWindow = 6;
        static final int TRANSACTION_showCourseNotification = 7;
        static final int TRANSACTION_showCourseNotificationOnly = 8;
        static final int TRANSACTION_startReverse = 2;
        static final int TRANSACTION_stopCourseProjection = 9;
        static final int TRANSACTION_unregisterCourseWatchOverlayCallback = 25;
        static final int TRANSACTION_upgradeCourseProjectionSurfaceToFloat = 23;

        public static class Proxy implements ISportCastTransportAidl {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void cancelReverse(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void clearCourseVideoDragBounds(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void confirmCourseProjectionEndContinue(long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    this.mRemote.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void confirmCourseProjectionEndWithoutSave(long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    this.mRemote.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void dismissCourseProjectionInvalidResult() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    this.mRemote.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void finishCourseProjection(String str, ISportCastOperationCallback iSportCastOperationCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iSportCastOperationCallback);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return ISportCastTransportAidl.DESCRIPTOR;
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public boolean isCourseProjectionPaused() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    this.mRemote.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public boolean isSportCastSupported(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void pauseCourseProjectionFromVideo(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void registerCourseWatchOverlayCallback(ICourseWatchOverlayCallback iCourseWatchOverlayCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iCourseWatchOverlayCallback);
                    this.mRemote.transact(24, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void reportForegroundConsentDialogUnavailable(long j) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    this.mRemote.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void reportForegroundConsentResult(long j, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(20, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void reportMainAppForeground(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void reportPhoneSportStatus(long j, int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void resumeCourseProjectionFromVideo(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void setCoursePageForeground(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(19, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void setCourseProjectionSurfaceMode(String str, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(22, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void setCourseVideoDragBounds(String str, int i, int i2, int i3, int i4) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void showCourseFloatWindow(String str, ISportCastOperationCallback iSportCastOperationCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iSportCastOperationCallback);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void showCourseNotification(String str, ISportCastOperationCallback iSportCastOperationCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iSportCastOperationCallback);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void showCourseNotificationOnly(String str, ISportCastOperationCallback iSportCastOperationCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iSportCastOperationCallback);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void startReverse(String str, String str2, int i, int i2, int i3, int i4, String str3, int i5, boolean z, PendingIntent pendingIntent, ISportCastReverseCallback iSportCastReverseCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(i4);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeInt(i5);
                    parcelObtain.writeInt(z ? 1 : 0);
                    a.d(parcelObtain, pendingIntent, 0);
                    parcelObtain.writeStrongInterface(iSportCastReverseCallback);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void stopCourseProjection(String str, ISportCastOperationCallback iSportCastOperationCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iSportCastOperationCallback);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void unregisterCourseWatchOverlayCallback(ICourseWatchOverlayCallback iCourseWatchOverlayCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iCourseWatchOverlayCallback);
                    this.mRemote.transact(25, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
            public void upgradeCourseProjectionSurfaceToFloat(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastTransportAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(23, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISportCastTransportAidl.DESCRIPTOR);
        }

        public static ISportCastTransportAidl asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISportCastTransportAidl.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISportCastTransportAidl)) ? new Proxy(iBinder) : (ISportCastTransportAidl) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISportCastTransportAidl.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(ISportCastTransportAidl.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    boolean zIsSportCastSupported = isSportCastSupported(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsSportCastSupported ? 1 : 0);
                    return true;
                case 2:
                    String string = parcel.readString();
                    String string2 = parcel.readString();
                    int i3 = parcel.readInt();
                    int i4 = parcel.readInt();
                    int i5 = parcel.readInt();
                    int i6 = parcel.readInt();
                    String string3 = parcel.readString();
                    boolean z = false;
                    int i7 = parcel.readInt();
                    if (parcel.readInt() != 0) {
                        z = true;
                    }
                    startReverse(string, string2, i3, i4, i5, i6, string3, i7, z, (PendingIntent) a.c(parcel, PendingIntent.CREATOR), ISportCastReverseCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 3:
                    cancelReverse(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    reportPhoneSportStatus(parcel.readLong(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    reportMainAppForeground(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 6:
                    showCourseFloatWindow(parcel.readString(), ISportCastOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 7:
                    showCourseNotification(parcel.readString(), ISportCastOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 8:
                    showCourseNotificationOnly(parcel.readString(), ISportCastOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 9:
                    stopCourseProjection(parcel.readString(), ISportCastOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 10:
                    finishCourseProjection(parcel.readString(), ISportCastOperationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 11:
                    setCourseVideoDragBounds(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 12:
                    clearCourseVideoDragBounds(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 13:
                    pauseCourseProjectionFromVideo(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 14:
                    resumeCourseProjectionFromVideo(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 15:
                    boolean zIsCourseProjectionPaused = isCourseProjectionPaused();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsCourseProjectionPaused ? 1 : 0);
                    return true;
                case 16:
                    confirmCourseProjectionEndContinue(parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 17:
                    confirmCourseProjectionEndWithoutSave(parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 18:
                    dismissCourseProjectionInvalidResult();
                    parcel2.writeNoException();
                    return true;
                case 19:
                    setCoursePageForeground(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 20:
                    reportForegroundConsentResult(parcel.readLong(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 21:
                    reportForegroundConsentDialogUnavailable(parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 22:
                    setCourseProjectionSurfaceMode(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 23:
                    upgradeCourseProjectionSurfaceToFloat(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 24:
                    registerCourseWatchOverlayCallback(ICourseWatchOverlayCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 25:
                    unregisterCourseWatchOverlayCallback(ICourseWatchOverlayCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    public static class a {
        public static <T> T c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        public static <T extends Parcelable> void d(Parcel parcel, T t, int i) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
            }
        }
    }

    void cancelReverse(String str) throws RemoteException;

    void clearCourseVideoDragBounds(String str) throws RemoteException;

    void confirmCourseProjectionEndContinue(long j) throws RemoteException;

    void confirmCourseProjectionEndWithoutSave(long j) throws RemoteException;

    void dismissCourseProjectionInvalidResult() throws RemoteException;

    void finishCourseProjection(String str, ISportCastOperationCallback iSportCastOperationCallback) throws RemoteException;

    boolean isCourseProjectionPaused() throws RemoteException;

    boolean isSportCastSupported(String str) throws RemoteException;

    void pauseCourseProjectionFromVideo(String str) throws RemoteException;

    void registerCourseWatchOverlayCallback(ICourseWatchOverlayCallback iCourseWatchOverlayCallback) throws RemoteException;

    void reportForegroundConsentDialogUnavailable(long j) throws RemoteException;

    void reportForegroundConsentResult(long j, int i) throws RemoteException;

    void reportMainAppForeground(boolean z) throws RemoteException;

    void reportPhoneSportStatus(long j, int i, int i2) throws RemoteException;

    void resumeCourseProjectionFromVideo(String str) throws RemoteException;

    void setCoursePageForeground(boolean z) throws RemoteException;

    void setCourseProjectionSurfaceMode(String str, int i) throws RemoteException;

    void setCourseVideoDragBounds(String str, int i, int i2, int i3, int i4) throws RemoteException;

    void showCourseFloatWindow(String str, ISportCastOperationCallback iSportCastOperationCallback) throws RemoteException;

    void showCourseNotification(String str, ISportCastOperationCallback iSportCastOperationCallback) throws RemoteException;

    void showCourseNotificationOnly(String str, ISportCastOperationCallback iSportCastOperationCallback) throws RemoteException;

    void startReverse(String str, String str2, int i, int i2, int i3, int i4, String str3, int i5, boolean z, PendingIntent pendingIntent, ISportCastReverseCallback iSportCastReverseCallback) throws RemoteException;

    void stopCourseProjection(String str, ISportCastOperationCallback iSportCastOperationCallback) throws RemoteException;

    void unregisterCourseWatchOverlayCallback(ICourseWatchOverlayCallback iCourseWatchOverlayCallback) throws RemoteException;

    void upgradeCourseProjectionSurfaceToFloat(String str) throws RemoteException;
}
