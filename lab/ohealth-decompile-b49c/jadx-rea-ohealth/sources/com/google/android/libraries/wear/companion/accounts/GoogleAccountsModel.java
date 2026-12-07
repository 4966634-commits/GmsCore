package com.google.android.libraries.wear.companion.accounts;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;

@PublicApi
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J \u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\t0\bH&J(\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\t0\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH&J$\u0010\u0010\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e0\tj\b\u0012\u0004\u0012\u00020\u000e`\u00110\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/accounts/GoogleAccountsModel;", "", "transferGoogleAccounts", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/android/libraries/wear/companion/accounts/AccountsTransferResult;", "abortTransfer", "", "getGoogleAccounts", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/common/result/Result;", "", "Lcom/google/android/libraries/wear/companion/accounts/GoogleAccount;", "Lcom/google/android/libraries/wear/companion/accounts/GetAccountsError;", "removeAccounts", "Lcom/google/android/libraries/wear/companion/accounts/RemoveAccountsError;", "accounts", "removeAllAccounts", "Lcom/google/android/libraries/wear/common/result/SuccessOr;", "java.com.google.android.libraries.wear.companion.accounts_accounts"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface GoogleAccountsModel {
    void abortTransfer();

    ValueStream<Result<List<GoogleAccount>, GetAccountsError>> getGoogleAccounts();

    SingleValueStream<Result<Unit, RemoveAccountsError>> removeAccounts(List<GoogleAccount> accounts);

    SingleValueStream<Result<Unit, RemoveAccountsError>> removeAllAccounts();

    SingleValueStream<AccountsTransferResult> transferGoogleAccounts();
}
