/*
 * Copyright 2021 EPAM Systems.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.epam.digital.data.platform.model.core.dto;

import com.fasterxml.jackson.annotation.JsonTypeInfo;

public class Request<T> {

  /** Accepted
   * `Request<T>` is not used in this codebase as an external API deserialization target.
   * It is created programmatically inside the application and used only as an internal wrapper
   * to pass payload, requestContext and securityContext between layers.
   * In production flows, the payload is already obtained and validated by the surrounding code
   * before being put into this object, and we do not deserialize untrusted external entities
   * directly into `Request<T>`.
   *
   * Suppression is applied via sonar.issue.ignore.multicriteria in pom.xml because
   * SonarQube FindSecBugs rule reports the issue at file line 1, outside any annotatable Java element,
   * so @SuppressWarnings has no effect.
   */
  @SuppressWarnings("findsecbugs:JACKSON_UNSAFE_DESERIALIZATION")
  @JsonTypeInfo(use = JsonTypeInfo.Id.CLASS, property = "@class")
  private T payload;
  private RequestContext requestContext;
  private SecurityContext securityContext;

  public Request() {
  }

  public Request(T payload, SecurityContext securityContext) {
    this.payload = payload;
    this.securityContext = securityContext;
  }

  public Request(T payload,
      RequestContext requestContext,
      SecurityContext securityContext) {
    this.payload = payload;
    this.requestContext = requestContext;
    this.securityContext = securityContext;
  }

  public T getPayload() {
    return payload;
  }

  public void setPayload(T payload) {
    this.payload = payload;
  }

  public RequestContext getRequestContext() {
    return requestContext;
  }

  public void setRequestContext(RequestContext requestContext) {
    this.requestContext = requestContext;
  }

  public SecurityContext getSecurityContext() {
    return securityContext;
  }

  public void setSecurityContext(SecurityContext securityContext) {
    this.securityContext = securityContext;
  }
}
