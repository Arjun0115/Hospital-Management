package com.com.hospitalmanagement.hm.common.bulkEngi.handler;


public interface BulkUploadHandler<Req , Res> {

    Res process(Req req) ;


}
