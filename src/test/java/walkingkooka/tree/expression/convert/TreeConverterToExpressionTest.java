/*
 * Copyright 2020 Miroslav Pokorny (github.com/mP1)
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
 *
 */

package walkingkooka.tree.expression.convert;

import org.junit.jupiter.api.Test;
import walkingkooka.Cast;
import walkingkooka.tree.expression.Expression;
import walkingkooka.tree.expression.HasExpression;

import java.util.Optional;

public final class TreeConverterToExpressionTest extends TreeConverterTestCase<TreeConverterToExpression<TreeConverterContext>> {

    private final static Expression EXPRESSION = Expression.value("Hello");

    private final static HasExpression HAS_EXPRESSION = new HasExpression() {

        @Override
        public Optional<Expression> expression() {
            return Optional.of(EXPRESSION);
        }
    };

    @Test
    public void testConvertStringToStringFails() {
        this.convertFails(
            "Hello",
            String.class
        );
    }

    @Test
    public void testConvertHasExpressionToNonExpression() {
        this.convertFails(
            HAS_EXPRESSION,
            Void.class
        );
    }

    @Test
    public void testConvertHasExpressionToExpression() {
        this.convertAndCheck(
            HAS_EXPRESSION,
            Expression.class,
            EXPRESSION
        );
    }

    @Test
    public void testConvertHasExpressionEmptyToExpression() {
        this.convertFails(
            new HasExpression() {
                @Override
                public Optional<Expression> expression() {
                    return Optional.empty();
                }
            },
            Expression.class
        );
    }

    @Override
    public TreeConverterToExpression<TreeConverterContext> createConverter() {
        return TreeConverterToExpression.instance();
    }

    // toString.........................................................................................................

    @Test
    public void testToString() {
        this.toStringAndCheck(
            TreeConverterToExpression.instance(),
            "to Expression"
        );
    }

    // class............................................................................................................

    @Override
    public Class<TreeConverterToExpression<TreeConverterContext>> type() {
        return Cast.to(TreeConverterToExpression.class);
    }

    @Override
    public String typeNamePrefix() {
        return TreeConverter.class.getSimpleName();
    }
}
