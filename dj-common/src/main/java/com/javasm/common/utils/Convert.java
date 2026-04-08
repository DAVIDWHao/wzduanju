package com.javasm.common.utils;

public interface Convert<R,T> {
    /**
     * 把原对象转换为目标对象
     * @param source
     * @param target
     */
    void  convert(R source,T target);
}
