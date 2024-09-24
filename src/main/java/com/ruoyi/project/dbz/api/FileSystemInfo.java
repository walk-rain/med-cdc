package com.ruoyi.project.dbz.api;

public class FileSystemInfo {
  private String filesystem;
  private String type;
  private String size;
  private String used;
  private String avail;
  private String usePercent;
  private String mountedOn;

  public FileSystemInfo() {
  }

  public FileSystemInfo(String filesystem, String type, String size, String used, String avail, String usePercent, String mountedOn) {
    this.filesystem = filesystem;
    this.type = type;
    this.size = size;
    this.used = used;
    this.avail = avail;
    this.usePercent = usePercent;
    this.mountedOn = mountedOn;
  }

  public String getFilesystem() {
    return filesystem;
  }

  public void setFilesystem(String filesystem) {
    this.filesystem = filesystem;
  }

  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public String getSize() {
    return size;
  }

  public void setSize(String size) {
    this.size = size;
  }

  public String getUsed() {
    return used;
  }

  public void setUsed(String used) {
    this.used = used;
  }

  public String getAvail() {
    return avail;
  }

  public void setAvail(String avail) {
    this.avail = avail;
  }

  public String getUsePercent() {
    return usePercent;
  }

  public void setUsePercent(String usePercent) {
    this.usePercent = usePercent;
  }

  public String getMountedOn() {
    return mountedOn;
  }

  public void setMountedOn(String mountedOn) {
    this.mountedOn = mountedOn;
  }

  @Override
  public String toString() {
    return "FileSystemInfo{" +
        "filesystem='" + filesystem + '\'' +
        ", type='" + type + '\'' +
        ", size='" + size + '\'' +
        ", used='" + used + '\'' +
        ", avail='" + avail + '\'' +
        ", usePercent='" + usePercent + '\'' +
        ", mountedOn='" + mountedOn + '\'' +
        '}';
  }
}
