/**
 * 此包及子软体包放置的接口类通常在 API 层有直接实现。除 {@link net.manametal.oapi.api.api.impl impl} 软体包。<br />
 * impl 软体包放置不由 API 层实现的类，它由实现层供应者提供具体实现。
 *
 * @implSpec 接口永远优先于实现。即便是 API 层提供的实现类（通常是数据类），持有者也应当使用接口。
 * 在实现层可能会采用动态数据对象实现与传递，定向投射会导致投射错误。
 * @see net.manametal.oapi.api.api.impl
 */
package net.manametal.oapi.api.api;
