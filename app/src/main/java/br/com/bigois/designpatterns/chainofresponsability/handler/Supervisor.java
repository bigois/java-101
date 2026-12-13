package br.com.bigois.designpatterns.chainofresponsability.handler;

import br.com.bigois.designpatterns.chainofresponsability.domain.Reimbursement;
import br.com.bigois.designpatterns.chainofresponsability.handler.core.AbstractReimbursementHandler;
import br.com.bigois.designpatterns.chainofresponsability.handler.core.ReimbursementHandler;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.math.BigDecimal;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class Supervisor extends AbstractReimbursementHandler {
	private static final BigDecimal APPROVAL_LIMIT = new BigDecimal("1000");

	public Supervisor(ReimbursementHandler next) {
		super(next);
	}

	@Override
	protected boolean canApprove(@NonNull Reimbursement reimbursement) {
		return reimbursement.amount().compareTo(APPROVAL_LIMIT) <= 0;
	}

	@Override
	protected void approve(@NonNull Reimbursement reimbursement) {
		System.out.println("> supervisor approved the reimbursement");
	}
}
