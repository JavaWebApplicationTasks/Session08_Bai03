package com.fintech.dto;

import com.fintech.validation.MultipleOfTenThousand;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class WithdrawRequestDto {

    @NotNull(message = "Số tiền rút không được để trống")

    @Min(value = 50000, message = "Số tiền rút tối thiểu phải là 50.000 VNĐ")

    @MultipleOfTenThousand(message = "Máy ATM chỉ hỗ trợ rút mệnh giá chẵn (bội số của 10.000 VNĐ)")
    private Long withdrawAmount;

    public WithdrawRequestDto() {
    }

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}