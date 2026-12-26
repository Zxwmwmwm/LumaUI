package luma.ui;
/** In integrated modes the launcher's button owns entry; separate mode restores L. */
final class BubblePolicy {static boolean show(int integrationMode,boolean panelOpen){return integrationMode==0&&!panelOpen;}}
