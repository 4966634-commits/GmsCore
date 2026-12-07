package com.oplus.aiunit.core.protocol.common;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.security.cryptauth.lib.securegcm.SecureGcmProto;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;

/* loaded from: classes7.dex */
public enum ErrorCode {
    UNKNOWN(-1),
    kErrorNone(0),
    kErrorOperationNoPerm(1),
    kErrorNoSuchFileOrDirectory(2),
    kErrorIOError(5),
    kErrorParamLengthMismatch(7),
    kErrorNoMemory(12),
    kErrorPermissionDenied(13),
    kErrorBusy(16),
    kErrorFileExists(17),
    kErrorNotADirectory(20),
    kErrorIsADirectory(21),
    kErrorInvalidParam(22),
    kErrorTooManyFiles(24),
    kErrorFileTooBig(27),
    kErrorReadOnlyFile(30),
    kErrorOutOfMathDomain(33),
    kErrorOutOfMathRange(34),
    kErrorFileNameTooLong(36),
    kErrorMethodNotImplement(38),
    kErrorDirectoryNotEmpty(39),
    kErrorNoDataAvailable(61),
    kErrorTimeOut(62),
    kErrorOutOfResources(63),
    kErrorCommunication(70),
    kErrorProtocol(71),
    kErrorCannotExecASharedLib(83),
    kErrorNoBufferSpace(105),
    kErrorRemoteDead(106),
    KErrorNetworkUnavailable(107),
    kErrorStop(108),
    kErrorRequestLimit(109),
    kErrorCancelledByUser(110),
    kErrorEnvFailed(200),
    kErrorGetRuntime(201),
    kErrorInterrupt(202),
    kErrorNewTask(203),
    kErrorScheduleApi(204),
    kErrorTaskPending(205),
    kErrorRepeatedTask(206),
    kErrorInvalidTask(207),
    kErrorRepeatedLlmTask(208),
    kErrorEnvBattery(211),
    kErrorEnvMemory(212),
    kErrorEnvGaming(213),
    kErrorEnvNetwork(214),
    kErrorEnvPower(215),
    kErrorEnvTemperature(216),
    kErrorScreenState(217),
    kErrorLlmOapAlive(218),
    kErrorChargeState(219),
    kErrorEngineNotFound(300),
    kErrorConfigFileInvalid(301),
    kErrorConfigInvalid(302),
    kErrorModelFileNotFound(303),
    kErrorModelFileInvalid(304),
    kErrorInvalidServiceState(305),
    kErrorCodeExpiration(306),
    kErrorNotReady(307),
    kErrorVersionMismatch(308),
    kErrorServiceVersionOutOfDate(309),
    kErrorClientVersionOutOfDate(310),
    kErrorNoNeed(311),
    kErrorPluginVersion(312),
    kErrorPluginManifest(313),
    kErrorCheckSumInvalid(314),
    kErrorOaaNotFound(350),
    kErrorNotInit(400),
    kErrorPluginNotFound(401),
    kErrorPluginNoVersion(402),
    kErrorPluginNoPluginImplementation(403),
    kErrorPluginClassNotInstantiation(404),
    kErrorAssetsFilesIllegal(405),
    kErrorAssetsCopyFailed(406),
    kErrorPluginLoadFailed(407),
    kErrorNoClassLoader(408),
    kErrorNoPluginContext(409),
    kErrorPluginPathNotExists(410),
    KErrorClassNotFound(SecureGcmProto.GcmDeviceInfo.SUPPORTED_SOFTWARE_FEATURES_FIELD_NUMBER),
    kErrorMDPError(500),
    kErrorSynchronizeFailed(501),
    kErrorPluginNotUsable(502),
    kErrorFileCRCError(503),
    kErrorNoUpdate(504),
    kErrorNoRemoteConfig(505),
    kErrorConfigNotIllegalNoDownloadParam(506),
    kErrorDownloadError(507),
    kErrorSyncFailed(508),
    kErrorDetectorHasEmptyEngine(509),
    kErrorDetectorUpdateSubEngineFailed(510),
    kErrorUnknownConfig(511),
    kErrorDownloadNotAllowed(512),
    kErrorUpdateInMainThread(513),
    kErrorUpdateButNoListener(ScreenMirrorSportProto.DataType.DETAIL_AVG_VERTICAL_OSCILLATION_VALUE),
    kErrorUpdateWaitFailed(515),
    kErrorRouteDisabled(600),
    kErrorRouteNotFound(601),
    kErrorApiLevelNotSupported(TypedValues.TransitionType.TYPE_DURATION),
    kErrorSdkVersionNotSupported(701),
    kErrorAIUnitVersionNotSupported(702),
    kErrorOSVersionNotSupported(ScreenMirrorSportProto.OPPO_SPORT_TYPE.BIATHLON_VALUE),
    kErrorDeviceNotSupported(704),
    kErrorUnitNotFound(800),
    kErrorDetectorNotFound(ScreenMirrorSportProto.OPPO_SPORT_TYPE.SURFING_VALUE),
    kErrorAuthorizeFail(ScreenMirrorSportProto.OPPO_SPORT_TYPE.SAILBOAT_VALUE),
    kErrorRouterFail(ScreenMirrorSportProto.OPPO_SPORT_TYPE.MOTORBOAT_VALUE),
    kErrorAttachFail(ScreenMirrorSportProto.OPPO_SPORT_TYPE.CANOE_AND_KAYAK_VALUE),
    kErrorProcessFail(ScreenMirrorSportProto.OPPO_SPORT_TYPE.DRIFTING_VALUE),
    kErrorLowMemory(900),
    kErrorLowBattery(901),
    kErrorLowPowerSaveModel(902),
    kErrorOverload(903),
    kErrorHighTemperature(904),
    kErrorUserForceLocal(905),
    kErrorPrivacyReject(906),
    kErrorUrlEmpty(ScreenMirrorSportProto.OPPO_SPORT_TYPE.SHUTTLECOCK_KICKING_VALUE),
    kErrorNoInternet(950),
    kErrorNoDownload(951),
    kErrorSwitchClose(952),
    kErrorNoApply(953),
    kErrorApplying(954),
    kErrorApplyFail(955),
    kErrorNoAccount(956),
    kErrorOffline(957),
    kErrorDetectNotInit(958),
    kErrorDetectNotAvailable(959),
    kErrorInProcessing(960),
    kErrorDetectNotInstalled(961),
    kErrorConcurrencyError(962);

    private int value;

    ErrorCode(int i) {
        this.value = i;
    }

    public static ErrorCode find(int i) {
        ErrorCode errorCode;
        int i2 = 0;
        while (true) {
            if (i2 >= values().length) {
                errorCode = null;
                break;
            }
            if (values()[i2].equals(i)) {
                errorCode = values()[i2];
                break;
            }
            i2++;
        }
        return errorCode == null ? UNKNOWN : errorCode;
    }

    public boolean equals(int i) {
        return this.value == i;
    }

    public int value() {
        return this.value;
    }
}
