package com.example.leaf.payload;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Getter
@ToString
@NoArgsConstructor
public class CallbackPayload {
  // Hub 서버가 보내는 JSON 키값과 동일해야 합니다.
  private Long txId;
  private String message;
}