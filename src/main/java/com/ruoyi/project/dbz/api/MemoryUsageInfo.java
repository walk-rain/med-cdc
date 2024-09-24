package com.ruoyi.project.dbz.api;

public class MemoryUsageInfo {
  private long totalMemory;
  private long usedMemory;
  private long freeMemory;
  private long sharedMemory;
  private long bufferCache;
  private long availableMemory;
  private long totalSwap;
  private long usedSwap;
  private long freeSwap;

  public long getTotalMemory() {
    return totalMemory;
  }

  public void setTotalMemory(long totalMemory) {
    this.totalMemory = totalMemory;
  }

  public long getUsedMemory() {
    return usedMemory;
  }

  public void setUsedMemory(long usedMemory) {
    this.usedMemory = usedMemory;
  }

  public long getFreeMemory() {
    return freeMemory;
  }

  public void setFreeMemory(long freeMemory) {
    this.freeMemory = freeMemory;
  }

  public long getSharedMemory() {
    return sharedMemory;
  }

  public void setSharedMemory(long sharedMemory) {
    this.sharedMemory = sharedMemory;
  }

  public long getBufferCache() {
    return bufferCache;
  }

  public void setBufferCache(long bufferCache) {
    this.bufferCache = bufferCache;
  }

  public long getAvailableMemory() {
    return availableMemory;
  }

  public void setAvailableMemory(long availableMemory) {
    this.availableMemory = availableMemory;
  }

  public long getTotalSwap() {
    return totalSwap;
  }

  public void setTotalSwap(long totalSwap) {
    this.totalSwap = totalSwap;
  }

  public long getUsedSwap() {
    return usedSwap;
  }

  public void setUsedSwap(long usedSwap) {
    this.usedSwap = usedSwap;
  }

  public long getFreeSwap() {
    return freeSwap;
  }

  public void setFreeSwap(long freeSwap) {
    this.freeSwap = freeSwap;
  }

  @Override
  public String toString() {
    return String.format("Mem: Total: %dMB, Used: %dMB, Free: %dMB, Shared: %dMB, Buff/Cache: %dMB, Available: %dMB\n" +
            "Swap: Total: %dMB, Used: %dMB, Free: %dMB",
        totalMemory, usedMemory, freeMemory, sharedMemory, bufferCache, availableMemory,
        totalSwap, usedSwap, freeSwap);
  }
}
