package com.gu.tagmanagement

import java.util.Base64

import org.apache.thrift.protocol.TCompactProtocol
import org.apache.thrift.transport.TMemoryInputTransport

import scala.io.Source

class TagWireCompatibilityTest extends munit.FunSuite {
  test("decode a compact-protocol Tag written by release 2.8.6") {
    val fixture = Source.fromResource("tag-2.8.6.compact.thrift.base64")
    val encoded = try fixture.mkString.trim
    finally fixture.close()

    val bytes = Base64.getDecoder.decode(encoded)
    val tag = Tag.decode(new TCompactProtocol(new TMemoryInputTransport(bytes)))

    assertEquals(tag.id, 4201L)
    assertEquals(tag.`type`, TagType.Topic)
    assertEquals(tag.path, "technology/smoke-fixture")
    assertEquals(tag.pageId, 8301L)
    assertEquals(tag.section, Some(7L))
    assertEquals(tag.parents, Set(4200L))
    assertEquals(tag.description, Some("Synthetic previous-release topic"))
  }
}
