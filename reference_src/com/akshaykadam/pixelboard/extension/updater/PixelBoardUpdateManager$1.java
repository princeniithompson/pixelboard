package com.akshaykadam.pixelboard.extension.updater;

class PixelBoardUpdateManager$1 extends BroadcastReceiver {
    final PixelBoardUpdateManager this$0;
    final Context val$appContext;
    final Runnable val$onStateChanged;
    final long val$targetDownloadId;

    PixelBoardUpdateManager$1(PixelBoardUpdateManager p0, long p1, Runnable p2, Context p3) {
        val$targetDownloadId = p1;
        val$onStateChanged = p2;
        val$appContext = p3;
        this$0 = p0;
        new BroadcastReceiver();
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        if (if-eqz(p1)) goto L_d0;
        p1.getAction();
        String.equals(Intent.getAction(..));
        if (if-nez(String.equals(..))) goto L_10;
      L_10:
        p1.getLongExtra("extra_download_id", -1L, v2);
        if (if-eqz(p1)) goto L_1f;
        return;
      L_1f:
        p0.getSystemService("download");
        if (if-nez(Context.getSystemService(..))) goto L_2a;
        return;
      L_2a:
        new DownloadManager$Query();
        new DownloadManager$Query(..).setFilterById(1);
        Context.getSystemService(..).query(new DownloadManager$Query(..));
        if (if-eqz(DownloadManager.query(..))) goto L_9f;
        DownloadManager.query(..).moveToFirst();
        if (if-eqz(Cursor.moveToFirst(..))) goto L_9f;
        DownloadManager.query(..).getColumnIndex("status");
        DownloadManager.query(..).getInt(Cursor.getColumnIndex(..));
        if (if-ne(Cursor.getInt(..), 8)) goto L_76;
        Context.getSystemService(..).getUriForDownloadedFile(val$targetDownloadId, 8);
        PixelBoardUpdateManager.-$$Nest$fputcurrentStatus(this$0, PixelBoardUpdateManager$Status.DOWNLOAD_COMPLETED);
        PixelBoardUpdateManager.-$$Nest$fputlastDownloadedApkUri(this$0, DownloadManager.getUriForDownloadedFile(..));
        if (if-eqz(val$onStateChanged)) goto L_70;
        PixelBoardUpdateManager.-$$Nest$smpostToMain(val$onStateChanged);
      L_70:
        if (if-eqz(DownloadManager.getUriForDownloadedFile(..))) goto L_92;
        PixelBoardUpdateManager.promptInstallApk(p0, DownloadManager.getUriForDownloadedFile(..));
      L_76:
        if (if-ne(val$onStateChanged, 16)) goto L_92;
        PixelBoardUpdateManager.-$$Nest$fputcurrentStatus(this$0, PixelBoardUpdateManager$Status.ERROR);
        PixelBoardUpdateManager.-$$Nest$fputlastErrorMessage(this$0, "Download failed");
        if (if-eqz(val$onStateChanged)) goto L_9f;
        PixelBoardUpdateManager.-$$Nest$smpostToMain(val$onStateChanged);
      L_92:
        if (if-eqz(DownloadManager.query(..))) goto L_9e;
        DownloadManager.query(..).close();
        Throwable.addSuppressed("Download failed");
      L_9e:
        throw val$onStateChanged;
      L_9f:
        if (if-eqz(DownloadManager.query(..))) goto L_a4;
        DownloadManager.query(..).close();
      L_a4:
        Context.unregisterReceiver(this);
      L_a9:
      L_ab:
        PixelBoardUpdateManager.-$$Nest$fputdownloadReceiver(this$0, 0);
        Log.w("PixelBoardUpdate", "Failed to inspect completed download", this$0);
        Context.unregisterReceiver(this);
      L_c1:
        return;
        Context.unregisterReceiver(this);
      L_ca:
        PixelBoardUpdateManager.-$$Nest$fputdownloadReceiver(this$0, 0);
        throw val$appContext;
      L_d0:
        return;
    }

}
