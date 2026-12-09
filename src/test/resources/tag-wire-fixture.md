# Historical tag fixture

[`tag-2.8.6.compact.thrift.base64`](tag-2.8.6.compact.thrift.base64) is a synthetic `Tag` written in Thrift compact protocol using the published `com.gu:tags-thrift-schema_2.13:2.8.6` artifact, with `scrooge-core_2.13:23.11.0` and `libthrift:0.24.0`.

[`TagWireCompatibilityTest`](../scala/com/gu/tagmanagement/TagWireCompatibilityTest.scala) records the expected values. Keep the fixture fixed so it continues to test data written by the published codec.
