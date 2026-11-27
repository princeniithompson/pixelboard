package com.akshaykadam.pixelboard.extension.updater;

public final class ReleaseInfo {
    private static final long serialVersionUID = 1L;
    private final String apkDownloadUrl;
    private final String apkFileName;
    private final long apkSizeBytes;
    private final String changelog;
    private final String htmlUrl;
    private final String publishedAt;
    private final String title;
    private final String version;

    public ReleaseInfo(String p0, String p1, String p2, String p3, String p4, String p5, String p6, long p7) {
        new Object();
        if (if-nez(p0)) goto L_9;
      L_9:
        ReleaseInfo.cleanVersion("");
      L_d:
        version = ReleaseInfo.cleanVersion(..);
        if (if-nez(p1)) goto L_13;
      L_13:
        p1.trim();
      L_17:
        title = String.trim(..);
        if (if-nez(p2)) goto L_1d;
      L_1d:
        p2.trim();
      L_21:
        changelog = String.trim(..);
        if (if-nez(p3)) goto L_27;
      L_27:
        p3.trim();
      L_2b:
        publishedAt = String.trim(..);
        if (if-nez(p4)) goto L_31;
      L_31:
        p4.trim();
      L_35:
        htmlUrl = String.trim(..);
        if (if-nez(p5)) goto L_3b;
      L_3b:
        p5.trim();
      L_3f:
        apkDownloadUrl = String.trim(..);
        if (if-nez(p6)) goto L_44;
      L_44:
        p6.trim();
      L_48:
        apkFileName = String.trim(..);
        apkSizeBytes = p7;
        return;
    }

    public static String cleanVersion(String p0) {
        if (if-nez(p0)) goto L_5;
        return "";
      L_5:
        "".trim();
        String.trim(..).startsWith("v");
        if (if-nez(String.startsWith(..))) goto L_19;
        String.trim(..).startsWith("V");
        if (if-eqz(String.startsWith(..))) goto L_22;
      L_19:
        String.trim(..).substring(1);
        String.substring(..).trim();
      L_22:
        return String.trim(..);
    }

    public static int compareVersions(String p0, String p1) {
        ReleaseInfo.cleanVersion(p0);
        ReleaseInfo.cleanVersion(p1);
        ReleaseInfo.cleanVersion(..).split("[.-]");
        ReleaseInfo.cleanVersion(..).split("[.-]");
        Math.max("[.-]", v1);
      L_1a:
        if (if-ge(0, Math.max(..))) goto L_3e;
        if (if-ge(0, v3)) goto L_28;
        ReleaseInfo.parseIntegerSegment(v3);
      L_28:
      L_29:
        if (if-ge(0, v4)) goto L_33;
        ReleaseInfo.parseIntegerSegment(v4);
      L_33:
      L_34:
        if (if-eq(0, 0)) goto L_3b;
        Integer.compare(0, 0);
        return Integer.compare(..);
      L_3b:
      L_3e:
        return 0;
    }

    private static int parseIntegerSegment(String p0) {
        if (if-eqz(p0)) goto L_37;
        p0.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_a;
      L_a:
        new StringBuilder();
        p0.toCharArray();
      L_15:
        if (if-ge(0, v2)) goto L_25;
        Character.isDigit(v4);
        if (if-eqz(Character.isDigit(..))) goto L_25;
        new StringBuilder(..).append(v4);
      L_25:
        new StringBuilder(..).length();
        if (if-nez(StringBuilder.length(..))) goto L_2c;
        return 0;
      L_2c:
        new StringBuilder(..).toString();
        Integer.parseInt(StringBuilder.toString(..));
        return Integer.parseInt(..);
        return 0;
      L_37:
        return 0;
    }

    public String getApkDownloadUrl() {
        return apkDownloadUrl;
    }

    public String getApkFileName() {
        apkFileName.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_24;
        new StringBuilder();
        new StringBuilder(..).append("PixelBoard-");
        StringBuilder.append(..).append(version);
        StringBuilder.append(..).append(".apk");
        StringBuilder.append(..).toString();
      L_24:
      L_26:
        return apkFileName;
    }

    public long getApkSizeBytes() {
        return apkSizeBytes;
    }

    public String getChangelog() {
        return changelog;
    }

    public List getChangelogHighlights() {
        new ArrayList();
        ReleaseInfo.getParsedHighlights();
        ReleaseInfo.getParsedHighlights(..).iterator();
      L_d:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_4a;
        List.iterator(..).next();
        Iterator.next(..).hasDescription();
        if (if-eqz(ReleaseInfo$Highlight.hasDescription(..))) goto L_42;
        Iterator.next(..).getTitle();
        Iterator.next(..).getDescription();
        new StringBuilder();
        new StringBuilder(..).append(ReleaseInfo$Highlight.getTitle(..));
        StringBuilder.append(..).append(": ");
        StringBuilder.append(..).append(ReleaseInfo$Highlight.getDescription(..));
        StringBuilder.append(..).toString();
        new ArrayList(..).add(StringBuilder.toString(..));
      L_42:
        StringBuilder.toString(..).getTitle();
        new ArrayList(..).add(ReleaseInfo$Highlight.getTitle(..));
      L_49:
      L_4a:
        return new ArrayList(..);
    }

    public String getFormattedDate() {
        if (if-eqz(publishedAt)) goto L_47;
        publishedAt.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_d;
      L_d:
        new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        new SimpleDateFormat(..).parse(publishedAt);
        if (if-eqz(SimpleDateFormat.parse(..))) goto L_2e;
        Locale.getDefault();
        new SimpleDateFormat("MMM d, yyyy", Locale.getDefault(..));
        new SimpleDateFormat(..).format(SimpleDateFormat.parse(..));
        return SimpleDateFormat.format(..);
      L_2e:
        publishedAt.length();
        if (if-lt(String.length(..), 10)) goto L_42;
        publishedAt.substring(0, 10);
        return String.substring(..);
      L_42:
      L_44:
        return publishedAt;
      L_47:
        return "";
    }

    public String getFormattedFileSize() {
        if (if-gtz(apkSizeBytes)) goto L_b;
        return "";
      L_b:
        if (if-ltz(Color(0x3FF00000))) goto L_28;
        Double.valueOf(apkSizeBytes, v1);
        String.format(Locale.US, "%.1f MB", v0);
        return String.format(..);
      L_28:
        Double.valueOf(apkSizeBytes, "%.1f MB");
        String.format(Locale.US, "%.0f KB", v0);
        return String.format(..);
    }

    public String getHtmlUrl() {
        return htmlUrl;
    }

    public List getParsedHighlights() {
        new ArrayList();
        if (if-eqz(changelog)) goto L_156;
        changelog.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_13;
      L_13:
        changelog.split("\n");
      L_1e:
        if (if-ge(0, "\n")) goto L_155;
        String.startsWith("  ");
        if (if-nez(String.startsWith(..))) goto L_151;
        String.startsWith("\t");
        if (if-eqz(String.startsWith(..))) goto L_34;
      L_34:
        String.trim();
        String.trim(..).isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_40;
      L_40:
        String.trim(..).startsWith("#");
        if (if-nez(String.startsWith(..))) goto L_151;
        String.trim(..).startsWith("<");
        if (if-nez(String.startsWith(..))) goto L_151;
        String.trim(..).startsWith("![");
        if (if-eqz(String.startsWith(..))) goto L_5a;
      L_5a:
        String.trim(..).equals("---");
        if (if-nez(String.equals(..))) goto L_151;
        String.trim(..).equals("***");
        if (if-nez(String.equals(..))) goto L_151;
        String.trim(..).equals("___");
        if (if-eqz(String.equals(..))) goto L_74;
      L_74:
        String.trim(..).startsWith("- ");
        if (if-nez(String.startsWith(..))) goto L_8c;
        String.trim(..).startsWith("* ");
        if (if-nez(String.startsWith(..))) goto L_8c;
        String.trim(..).startsWith("• ");
        if (if-eqz(String.startsWith(..))) goto L_151;
      L_8c:
        String.trim(..).substring(2);
        String.substring(..).trim();
        String.trim(..).replaceAll("\\[([^\\]]+)\\]\\([^\\)]+\\)", "$1");
        String.replaceAll(..).replace("`", "");
        String.replace(..).replaceAll("(?<!\\w)_(.+?)_(?!\\w)", "$1");
        String.replaceAll(..).isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_b3;
      L_b3:
        String.replaceAll(..).startsWith("**");
        if (if-eqz(String.startsWith(..))) goto L_fc;
        String.replaceAll(..).indexOf("**", 2);
        if (if-le(String.indexOf(..), 2)) goto L_f3;
        String.replaceAll(..).substring(2, String.indexOf(..));
        String.substring(..).trim();
        String.replaceAll(..).substring(String.indexOf(..));
        String.substring(..).trim();
        String.trim(..).startsWith(":");
        if (if-eqz(String.startsWith(..))) goto L_e6;
        String.trim(..).substring(1);
        String.substring(..).trim();
      L_e6:
        String.trim(..).replace("**", "");
        String.replace(..).isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_f1;
      L_f1:
      L_f2:
      L_f3:
        String.replace(..).replace(String.isEmpty(..), "");
        String.replace(..).trim();
      L_fb:
      L_fc:
        String.replace(..).contains(": ");
        if (if-eqz(String.contains(..))) goto L_12c;
        String.replace(..).startsWith("http");
        if (if-nez(String.startsWith(..))) goto L_12c;
        String.replace(..).indexOf(": ");
        String.replace(..).substring(0, String.indexOf(..));
        String.substring(..).replace(String.isEmpty(..), "");
        String.replace(..).trim();
        String.replace(..).substring(String.indexOf(..));
        String.substring(..).replace(String.isEmpty(..), "");
        String.replace(..).trim();
      L_12c:
        String.trim(..).replace(String.isEmpty(..), "");
        String.replace(..).trim();
      L_134:
        String.trim(..).endsWith(":");
        if (if-eqz(String.endsWith(..))) goto L_143;
        if (if-eqz(String.trim(..))) goto L_151;
        String.trim(..).isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_143;
      L_143:
        String.trim(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_151;
        new ReleaseInfo$Highlight(String.trim(..), String.trim(..));
        new ArrayList(..).add(new ReleaseInfo$Highlight(..));
      L_151:
      L_155:
        return new ArrayList(..);
      L_156:
        return new ArrayList(..);
    }

    public String getPublishedAt() {
        return publishedAt;
    }

    public String getTitle() {
        return title;
    }

    public String getVersion() {
        return version;
    }

    public boolean hasApkAsset() {
        if (if-eqz(apkDownloadUrl)) goto L_e;
        apkDownloadUrl.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_e;
      L_e:
      L_f:
        return 0;
    }

    public boolean isNewerThan(String p0) {
        ReleaseInfo.cleanVersion(p0);
        ReleaseInfo.compareVersions(version, ReleaseInfo.cleanVersion(..));
        if (if-lez(ReleaseInfo.compareVersions(..))) goto L_e;
      L_e:
      L_f:
        return 0;
    }

}
