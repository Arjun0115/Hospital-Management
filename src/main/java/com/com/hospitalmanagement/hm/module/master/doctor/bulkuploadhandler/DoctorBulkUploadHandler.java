package com.com.hospitalmanagement.hm.module.master.doctor.bulkuploadhandler;

import com.com.hospitalmanagement.hm.common.bulkEngi.handler.BulkUploadHandler;
import com.com.hospitalmanagement.hm.module.master.doctor.dto.request.DoctorRequestDTO;
import com.com.hospitalmanagement.hm.module.master.doctor.dto.response.DoctorResponseDTO;

public class DoctorBulkUploadHandler implements BulkUploadHandler<DoctorRequestDTO , DoctorResponseDTO> {


    @Override
    public DoctorResponseDTO process(DoctorRequestDTO doctorRequestDTO) {
        return null;
    }
}
