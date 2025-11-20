package com.example.leaf.controller;

import com.example.leaf.payload.CallbackPayload;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class LeafWorkerController {

  /**
   * Hub 서버(Server 2)로부터 작업을 수신하는 API
   */
  @PostMapping("/receive")
  public void receiveTask(@RequestBody CallbackPayload payload) {
    log.info("==========================================");
    log.info("🍃 [Leaf Node] 작업 수신 완료!");
    log.info("   - Payload: {}", payload);

    // 실제 업무 로직 수행 (예: 알림 발송, 로그 적재 등)
    processTask(payload);

    log.info("==========================================");
  }

  private void processTask(CallbackPayload payload) {
    // (예시) 0.1초 정도 걸리는 작업이라고 가정
    try {
      Thread.sleep(100);
      log.info("✅ [Leaf Node] 내부 로직 처리 성공.");
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}